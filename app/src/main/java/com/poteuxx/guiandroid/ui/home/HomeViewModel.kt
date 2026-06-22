package com.poteuxx.guiandroid.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.poteuxx.guiandroid.data.AppItem
import com.poteuxx.guiandroid.data.AppRepository
import com.poteuxx.guiandroid.data.SettingsRepository
import com.poteuxx.guiandroid.data.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: AppRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _apps = MutableStateFlow<List<AppItem>>(emptyList())
    val apps: StateFlow<List<AppItem>> = _apps.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val userPreferences: StateFlow<UserPreferences> = settingsRepository.userPreferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    init {
        loadApps()
    }

    private fun loadApps() {
        viewModelScope.launch {
            repository.getInstalledApps().collect {
                _apps.value = it
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun launchApp(packageName: String) {
        repository.launchApp(packageName)
    }

    fun updateGridColumns(columns: Int) {
        viewModelScope.launch { settingsRepository.updateGridColumns(columns) }
    }
}
