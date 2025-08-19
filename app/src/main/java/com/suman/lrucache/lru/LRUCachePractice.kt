package com.suman.lrucache.lru

class LRUCachePractice(private val capacity:Int) {
    val head = Node(0,0)
    val tail = Node(0,0)
    val hashMap = HashMap<Int,Node>()

    init {
        head.next = tail
        tail.prev = head
    }

    fun get(key:Int){
        if (key !in hashMap){return}
        val node = hashMap.getValue(key)
        removeNode(node)
        insertNodeAtEnd(node)
    }

    fun put(key: Int,value:Int){
        // if key exist in map
        if (key in hashMap){
            val node = hashMap.getValue(key)
            node.value = value
            removeNode(node)
            insertNodeAtEnd(node)
            return
        }
        if (hashMap.size == capacity){
            val node = head.next!!
            removeNode(node)
            hashMap.remove(node.key)
        }

        // insert node to map
        val node = Node(key,value)
        insertNodeAtEnd(node)
        hashMap[key] = node
    }

    private fun removeNode(node: Node){
        // H <> (1,10) <> (2,20) <> T
        node.prev?.next = node.next
        node.next?.prev = node.prev
    }

    private fun insertNodeAtEnd(node: Node){
        // H <-> T
        node.prev = tail.prev
        node.next = tail
        tail.prev!!.next = node
        tail.prev = node
    }

    fun printList(log: (String) -> Unit = { println(it) }) {
        println("-------------------------------------------")
        println("Current Status of List")

        var node = head.next
        while (node != null && node != tail){
            log("key = ${node.key} and value = ${node.value}")
            node = node.next
        }
    }
}