package com.example.touzpe.activity

import android.app.Fragment
import android.app.FragmentManager
import android.content.Context
import android.os.Bundle
import android.view.MotionEvent
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun addFragmentToActivity(manager: FragmentManager, fragment: Fragment, frameId: Int) {

        val transaction = manager.beginTransaction()
        /* transaction.setCustomAnimations(R.anim.enter_anim, R.anim.exit_anim);*/
        transaction.add(frameId, fragment).addToBackStack(null)
        transaction.commitAllowingStateLoss()

    }
    fun replaceAddFragmentToActivity(manager: FragmentManager, fragment: Fragment, frameId: Int) {

        val transaction = manager.beginTransaction()
        transaction.replace(frameId, fragment).addToBackStack(fragment.toString())
        transaction.commitAllowingStateLoss()
    }

    fun replaceFragmentToActivity(manager: FragmentManager, fragment: Fragment, frameId: Int) {

        val transaction = manager.beginTransaction()
        transaction.replace(frameId, fragment).addToBackStack(null)
        transaction.commitAllowingStateLoss()
    }

    fun replaceNotAddFragmentToActivity(manager: FragmentManager, fragment: Fragment, frameId: Int) {

        val transaction = manager.beginTransaction()
        transaction.replace(frameId, fragment)
        transaction.commitAllowingStateLoss()
    }

    fun replaceExitFragmentToActivity(manager: FragmentManager, fragment: Fragment, frameId: Int) {

        val transaction = manager.beginTransaction()
        transaction.replace(frameId, fragment)
        transaction.commitAllowingStateLoss()
    }

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {

        val view = currentFocus
        val ret = super.dispatchTouchEvent(event)

        if (view is EditText) {
            val w = currentFocus
            val location = IntArray(2)
            w!!.getLocationOnScreen(location)
            val x = event.rawX + w.left - location[0]
            val y = event.rawY + w.top - location[1]
            if (event.action == MotionEvent.ACTION_DOWN && (x < w.left || x >= w.right || y < w.top || y > w.bottom)) {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(window.currentFocus!!.windowToken, 0)
            }
        }
        return ret
    }

    override fun onResume() {
        super.onResume()
    }

}