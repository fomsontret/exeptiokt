import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import ru.netology.Comment
import ru.netology.Post
import ru.netology.PostNotFoundException
import ru.netology.WallService


class MainTest {

    @Before
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun addAssignsId() {
        val post = WallService.add(Post(text = "Test post"))
        assertTrue(post.id != 0)
    }

    @Test
    fun updateExistingReturnsTrue() {
        val addedPost = WallService.add(Post(text = "Original"))
        val update = Post(id = addedPost.id, text = "Updated")
        val result = WallService.update(update)
        assertTrue(result)
    }

    @Test
    fun updateNonExistingReturnsFalse() {
        WallService.add(Post(text = "Only post"))
        val update = Post(id = 999, text = "Won't work")
        val result = WallService.update(update)
        assertFalse(result)
    }

    @Test
    fun shouldAddCommentToExistingPost() {
        val post = WallService.add(Post(text = "Test post"))

        val comment = WallService.createComment(
            postId = post.id,
            comment = Comment(postId = post.id, text = "Test comment")
        )

        assertEquals(post.id, comment.postId)
        assertTrue(comment.id != 0)
        assertEquals("Test comment", comment.text)
    }

    @Test(expected = PostNotFoundException::class)
    fun shouldThrowExceptionIfPostNotFound() {
        WallService.createComment(
            postId = 999,
            comment = Comment(postId = 999, text = "No post")
        )
    }
}