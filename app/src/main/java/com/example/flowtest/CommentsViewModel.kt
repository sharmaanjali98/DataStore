package com.example.flowtest


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class CommentsViewModel : ViewModel() {

    private val repository = CommentsRepository(
        RetrofitInstance.apiService()
    )


    val commentState = MutableStateFlow(
        CommentApiState(
            Status.LOADING,
            CommentModel(), ""
        )
    )

    init {
        // Initiate a starting search with comment Id 1
        getNewComment(1)
    }

    // Function to get new Comments
    fun getNewComment(id: Int) {
        // initialize state as loading
        commentState.value = CommentApiState.loading()

        // use coroutine scope to let the api call run asynchronously
        viewModelScope.launch {
            // Collecting the data emitted by the function in repository
            repository.getComment(id)
                // handle errors like 404 not found, invalid id etc
                .catch {
                    commentState.value =
                        CommentApiState.error(it.message.toString())
                }
                // on the success response, data is set to state for observing and updating
                .collect {
                    commentState.value = CommentApiState.success(it.data)
                }
        }
    }
}