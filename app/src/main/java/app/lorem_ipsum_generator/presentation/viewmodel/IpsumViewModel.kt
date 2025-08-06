package app.lorem_ipsum_generator.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.lorem_ipsum_generator.domain.model.Ipsum
import app.lorem_ipsum_generator.domain.usecase.GetIpsumUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IpsumViewModel @Inject constructor(
    private val useCase: GetIpsumUseCase
): ViewModel() {

    var ipsum by mutableStateOf<Ipsum?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set


    init {
        fetchIpsum()
    }

    fun fetchIpsum() {
        viewModelScope.launch {
            isLoading = true
            error = null
            try {
                ipsum = useCase()
            } catch (e: Exception) {
                error = e.localizedMessage
            }
            finally {
                isLoading = false
            }
        }
    }


}