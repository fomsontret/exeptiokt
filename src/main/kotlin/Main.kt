package ru.netology

data class Post(
    val id: Int = 0,
    val ownerId: Int = 0,
    val fromId: Int = 0,
    val createdBy: Int = 0,
    val date: Int = 0,
    val text: String = "",
    val replyOwnerId: Int = 0,
    val replyPostId: Int = 0,
    val friendsOnly: Boolean = false,
    val copyright: String = "",
    val postType: String = "post",
    val canPin: Boolean = false,
    val canDelete: Boolean = false,
    val canEdit: Boolean = false,
    val isPinned: Boolean = false,
    val markedAsAds: Boolean = false,
    val isFavorite: Boolean = false,

    val comments: Comments = Comments(),
    val likes: Likes = Likes()
)

data class Comments(
    val count: Int = 0,
    val canPost: Boolean = true,
    val groupsCanPost: Boolean = true,
    val canClose: Boolean = true,
    val canOpen: Boolean = true
)

data class Likes(
    val count: Int = 0,
    val userLikes: Boolean = false,
    val canLike: Boolean = true,
    val canPublish: Boolean = true
)

class PostNotFoundException(message: String) : RuntimeException(message)

data class Comment(
    val id: Int = 0,
    val postId: Int,
    val fromId: Int = 0,
    val date: Int = 0,
    val text: String = ""
)

object WallService {

    private var posts = emptyArray<Post>()
    private var comments = emptyArray<Comment>()
    private var nextId = 1
    private var nextCommentId = 1

    fun add(post: Post): Post {
        val newPost = post.copy(id = nextId++)
        posts += newPost
        return newPost
    }

    fun update(post: Post): Boolean {
        for (i in posts.indices) {
            if (posts[i].id == post.id) {
                posts[i] = post.copy(id = posts[i].id)
                return true
            }
        }
        return false
    }

    fun printPosts() {
        for (post in posts) {
            println(post)
        }
    }

    fun clear() {
        posts = emptyArray()
        nextId = 1
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        val postExists = posts.any { it.id == postId }

        if (!postExists) {
            throw PostNotFoundException("Post with id=$postId not found")
        }

        val newComment = comment.copy(
            id = nextCommentId++,
            postId = postId
        )

        comments += newComment
        return newComment
    }
}



fun main() {
    val post1 = WallService.add(Post(text = "Hello"))
    val post2 = WallService.add(Post(text = "Second post"))

    WallService.printPosts()
    println("-----")

    val updatedPost = Post(id = post1.id, text = "Hello, updated!")
    val result = WallService.update(updatedPost)
    println("Update success: $result")
    println("-----")

    WallService.printPosts()

    val post = WallService.add(Post(text = "First post"))

    val comment = WallService.createComment(
        postId = post.id,
        comment = Comment(postId = post.id, text = "Nice post!")
    )

    println(comment)

    // Проверка исключения
    try {
        WallService.createComment(
            postId = 999,
            comment = Comment(postId = 999, text = "Oops")
        )
    } catch (e: PostNotFoundException) {
        println(e.message)
    }
}