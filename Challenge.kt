// Node class (already in repo, just for reference)
class Node<T>(val data: T) {
    var next: Node<T>? = null
}

// Function to get the nth element from last
fun <T> fromLast(head: Node<T>, endIndex: Int): Node<T>? {
    var slow: Node<T>? = head
    var fast: Node<T>? = head

    // Move fast pointer `endIndex` steps ahead
    repeat(endIndex) {
        fast = fast?.next
    }

    // Now move both until fast reaches the end
    while (fast?.next != null) {
        slow = slow?.next
        fast = fast?.next
    }

    return slow
}
