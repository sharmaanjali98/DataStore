package com.example.flowtest

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class CommentsRepository(private val apiService: ApiService) {
    fun getComment(id: Int): Flow<CommentApiState<CommentModel>> {
        return flow {

            val comment= apiService.getComments(id)



            emit(CommentApiState.success(comment))
        }.flowOn(Dispatchers.IO)
    }
}