package com.example.mvipractice.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mvipractice.intent.CounterIntent
import com.example.mvipractice.state.CounterState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.max

class CounterViewModel : ViewModel() {
    private val _state = MutableStateFlow(CounterState())
    val state = _state.asStateFlow()

    fun onClick(intent: CounterIntent) {
        when (intent) {
            CounterIntent.Increment -> {
                _state.update {
                    it.copy(count = it.count + 1)
                }
            }

            CounterIntent.Decrement -> {
                _state.update {
                    it.copy(count = max(0, it.count - 1))
                }
            }

            CounterIntent.Reset -> {
                _state.value = CounterState()
            }
        }
    }
}