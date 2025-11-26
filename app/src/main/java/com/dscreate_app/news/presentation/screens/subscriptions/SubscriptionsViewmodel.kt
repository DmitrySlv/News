@file:OptIn(ExperimentalCoroutinesApi::class)

package com.dscreate_app.news.presentation.screens.subscriptions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.query
import com.dscreate_app.news.domain.entity.Article
import com.dscreate_app.news.domain.usecases.AddSubscriptionUseCase
import com.dscreate_app.news.domain.usecases.ClearAllArticlesUseCase
import com.dscreate_app.news.domain.usecases.GetAllSubscriptionsUseCase
import com.dscreate_app.news.domain.usecases.GetArticlesByTopicsUseCase
import com.dscreate_app.news.domain.usecases.RemoveSubscriptionUseCase
import com.dscreate_app.news.domain.usecases.UpdateSubscribedArticlesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubscriptionsViewmodel @Inject constructor(
    private val addSubscriptionUseCase: AddSubscriptionUseCase,
    private val removeSubscriptionUseCase: RemoveSubscriptionUseCase,
    private val clearAllArticlesUseCase: ClearAllArticlesUseCase,
    private val getAllSubscriptionsUseCase: GetAllSubscriptionsUseCase,
    private val getArticlesByTopicsUseCase: GetArticlesByTopicsUseCase,
    private val updateSubscribedArticlesUseCase: UpdateSubscribedArticlesUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(SubscriptionState(""))
    val state = _state.asStateFlow()

    init {
        observeSubscriptions()
        observeSelectedTopics()
    }

    fun processCommand(command: SubscriptionsCommand) {
        when (command) {

            SubscriptionsCommand.ClearArticles -> {
                viewModelScope.launch {
                    val topics = state.value.selectedTopics
                    clearAllArticlesUseCase(topics)
                }
            }

            SubscriptionsCommand.ClickSubscribe -> {
                viewModelScope.launch {
                    _state.update { previousState ->
                        val topic = state.value.query.trim()
                        addSubscriptionUseCase(topic)
                        previousState.copy(query = "")
                    }
                }
            }

            is SubscriptionsCommand.InputTopic -> {
                _state.update { previousState ->
                    previousState.copy(query = command.query)
                }
            }

            SubscriptionsCommand.RefreshData -> {
                viewModelScope.launch {
                    updateSubscribedArticlesUseCase()
                }
            }

            is SubscriptionsCommand.RemoveSubscription -> {
                viewModelScope.launch {
                    removeSubscriptionUseCase(command.topic)
                }
            }

            is SubscriptionsCommand.ToggleTopicSelection -> {
                _state.update { previousState ->
                    val subscriptions = previousState.subscriptions.toMutableMap()
                    val isSelected = subscriptions[command.topic] ?: false
                    subscriptions[command.topic] = !isSelected
                    previousState.copy(subscriptions = subscriptions)
                }
            }
        }
    }

    private fun observeSubscriptions() {
        getAllSubscriptionsUseCase()
            .onEach { subscriptions ->
                _state.update { previousState ->
                    val updatedTopics = subscriptions.associateWith { topic ->
                        previousState.subscriptions[topic] ?: true
                    }
                    previousState.copy(subscriptions = updatedTopics)
                }
            }.launchIn(viewModelScope)
    }

    private fun observeSelectedTopics() {
        state.map { it.selectedTopics }
            .distinctUntilChanged() //среагирует только если были изменения в списке
            .flatMapLatest { //переключит flow на тот что в {}
                getArticlesByTopicsUseCase(it)
            }
            .onEach {
                _state.update { previousState ->
                    previousState.copy(articles = it)
                }
            }
            .launchIn(viewModelScope)
    }
}

sealed interface SubscriptionsCommand {

    data class InputTopic(val query: String) : SubscriptionsCommand

    data object ClickSubscribe : SubscriptionsCommand

    data object RefreshData : SubscriptionsCommand

    data class ToggleTopicSelection(val topic: String) : SubscriptionsCommand

    data object ClearArticles : SubscriptionsCommand

    data class RemoveSubscription(val topic: String) : SubscriptionsCommand

}

data class SubscriptionState(
    val query: String,
    val subscriptions: Map<String, Boolean> = emptyMap(), // Map - чтобы отображалось в фильтре вкл/выкл плажка
    val articles: List<Article> = emptyList(),
) {
    val subscribeButtonEnabled: Boolean
        get() = query.isNotBlank() //учитываются без пробелов и пустоты

    val selectedTopics: List<String>
        get() = subscriptions.filter { it.value }
            .map { it.key } //Заменяет значение св-ва зависящего от subscriptions через тело класса. it.value - фильтр по отмеченным и it.key - преобразование в коллекцию тем
}