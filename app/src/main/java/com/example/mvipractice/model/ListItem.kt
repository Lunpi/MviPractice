package com.example.mvipractice.model

data class ListItem(
    val id: String,
    val title: String,
    val content: String,
    val thumbnail: String? = null,
)

data class Post(
    val id: Int,
    val title: String,
    val body: String,
) {
    fun toListItem(): ListItem {
        return ListItem(
            id = id.toString(),
            title = title,
            content = body,
        )
    }
}

data class UserResponse(
    val results: List<User>
)
data class User(
    val id: Id,
    val name: Name,
    val picture: Picture,
) {
    data class Id(
        val name: String,
        val value: String?,
    )
    data class Name(
        val title: String,
        val first: String,
        val last: String,
    )
    data class Picture(
        val large: String,
        val medium: String,
        val thumbnail: String,
    )

    fun toListItem(): ListItem {
        return ListItem(
            id = id.value ?: java.util.UUID.randomUUID().toString(),
            title = name.title,
            content = "${name.first} ${name.last}",
            thumbnail = picture.thumbnail,
        )
    }
}
