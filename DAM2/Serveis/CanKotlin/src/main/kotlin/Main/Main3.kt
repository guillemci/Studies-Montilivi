package org.example.Main

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.example.Common.GeneradorTickets.seguentId

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


fun main(): Unit = runBlocking {
    launch(Dispatchers.Default) {
        println(seguentId())
    }
    launch(Dispatchers.Default) {
        println(seguentId())
        delay(timeMillis = 1000)
    }
    launch(Dispatchers.Default) {
        println(seguentId())
    }
}