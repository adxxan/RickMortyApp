package com.geeks.rickmortyapp.data.base

import android.view.View
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

abstract class BaseActivity : AppCompatActivity() {

    protected fun <T> observeState(state: StateFlow<T>, action: (T) -> Unit) {
        lifecycleScope.launch {
            state.collectLatest { value ->
                action(value)
            }
        }
    }

    protected fun showProgress(progressBar: ProgressBar) {
        progressBar.visibility = View.VISIBLE
    }

    protected fun hideProgress(progressBar: ProgressBar) {
        progressBar.visibility = View.GONE
    }
}
