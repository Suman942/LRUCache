package com.suman.lrucache.lru

class Node(
    val key: Int,
    var value:Int,
    var next:Node?= null,
    var prev:Node?=null
)