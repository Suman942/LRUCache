package com.suman.lrucache

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.suman.lrucache.lru.LRUCachePractice

class MainActivity : AppCompatActivity() {
    lateinit var tv: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         tv = findViewById<TextView>(R.id.tv)

        val cache = LRUCachePractice(3)

        log("Adding 1")
        cache.put(1, 10)
        cache.printList { log(it) }

        log("Adding 2")
        cache.put(2, 20)
        cache.printList { log(it) }

        log("Adding 3")
        cache.put(3, 30)
        cache.printList { log(it) }

        log("Get 2")
        cache.put(2, 20)
        cache.printList { log(it) }

        log("Get 3")
        cache.put(3, 30)
        cache.printList { log(it) }

    }

    private fun log(message: String) {
        tv.append(message + "\n")
    }
}