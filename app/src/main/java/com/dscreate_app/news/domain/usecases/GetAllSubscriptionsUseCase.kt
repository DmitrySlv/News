package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class GetAllSubscriptionsUseCase @Inject constructor(
   private val repository: INewsRepository
) {
    operator fun invoke() = repository.getAllSubscriptions()
}
