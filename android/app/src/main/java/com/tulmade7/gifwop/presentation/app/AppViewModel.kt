package com.tulmade7.gifwop.presentation.app

import androidx.lifecycle.ViewModel
import com.tulmade7.gifwop.core.navigation.Screen
import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.domain.model.Reading
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val _screen = MutableStateFlow<Screen>(Screen.Splash)
    val screen: StateFlow<Screen> = _screen.asStateFlow()

    private val backStack = mutableListOf<Screen>()
    private var caseIndex = 0
    private var attempt = 0

    fun openMenu() {
        backStack.clear()
        _screen.value = Screen.Menu
    }

    fun openCase() {
        caseIndex += 1
        attempt += 1
        backStack.clear()
        backStack.add(Screen.Menu)
        _screen.value = Screen.Game(caseIndex, attempt)
    }

    fun openCatalog(rulesTab: Boolean, fromBench: Boolean, readings: List<Reading>) {
        val current = _screen.value
        if (current !is Screen.Splash) backStack.add(current)
        _screen.value = Screen.Catalog(rulesTab, fromBench, readings)
    }

    fun showResult(result: CaseResult) {
        backStack.clear()
        backStack.add(Screen.Menu)
        _screen.value = Screen.GameOver(result)
    }

    fun back(): Boolean {
        val previous = backStack.removeLastOrNull() ?: return false
        _screen.value = previous
        return true
    }
}
