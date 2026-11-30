package ca.gbc.comp3074.MacdonaldSimas_Carlos.Lab11.ui

import ca.gbc.comp3074.MacdonaldSimas_Carlos.Lab11.model.User

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}