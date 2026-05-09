package com.dilipkrgupta.learn.kotlin.coroutines.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.dilipkrgupta.learn.kotlin.coroutines.R
import com.dilipkrgupta.learn.kotlin.coroutines.ui.basic.BasicActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.errorhandling.exceptionhandler.ExceptionHandlerActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.errorhandling.supervisor.IgnoreErrorAndContinueActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.errorhandling.trycatch.TryCatchActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.retrofit.parallel.ParallelNetworkCallsActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.retrofit.series.SeriesNetworkCallsActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.retrofit.single.SingleNetworkCallActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.room.RoomDBActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.task.onetask.LongRunningTaskActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.task.twotasks.TwoLongRunningTasksActivity
import com.dilipkrgupta.learn.kotlin.coroutines.ui.timeout.TimeoutActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun startSingleNetworkCallActivity() =
        startActivity(Intent(this@MainActivity, SingleNetworkCallActivity::class.java))


    fun startSeriesNetworkCallsActivity() =
        startActivity(Intent(this@MainActivity, SeriesNetworkCallsActivity::class.java))


    fun startParallelNetworkCallsActivity() =
        startActivity(Intent(this@MainActivity, ParallelNetworkCallsActivity::class.java))

    fun startRoomDatabaseActivity() =
        startActivity(Intent(this@MainActivity, RoomDBActivity::class.java))


    fun startTimeoutActivity() =
        startActivity(Intent(this@MainActivity, TimeoutActivity::class.java))


    fun startTryCatchActivity() =
        startActivity(Intent(this@MainActivity, TryCatchActivity::class.java))


    fun startExceptionHandlerActivity() =
        startActivity(Intent(this@MainActivity, ExceptionHandlerActivity::class.java))


    fun startIgnoreErrorAndContinueActivity() =
        startActivity(Intent(this@MainActivity, IgnoreErrorAndContinueActivity::class.java))


    fun startLongRunningTaskActivity() =
        startActivity(Intent(this@MainActivity, LongRunningTaskActivity::class.java))


    fun startTwoLongRunningTasksActivity() =
        startActivity(Intent(this@MainActivity, TwoLongRunningTasksActivity::class.java))


    fun startBasicActivity() =
        startActivity(Intent(this@MainActivity, BasicActivity::class.java))


}
