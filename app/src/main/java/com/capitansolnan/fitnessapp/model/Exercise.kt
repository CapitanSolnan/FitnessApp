package com.capitansolnan.fitnessapp.model

import com.google.gson.annotations.SerializedName

data class Exercise(
    @SerializedName(value = "exerciseId", alternate = ["id", "_id"])
    val exerciseId: String = "",

    @SerializedName(value = "name", alternate = ["title"])
    val name: String = "",

    @SerializedName(value = "gifUrl", alternate = ["gif", "image", "imageUrl"])
    var gifUrl: String = "",

    @SerializedName(value = "bodyParts", alternate = ["bodyPart", "body_parts"])
    val bodyParts: List<String> = emptyList(),

    @SerializedName(value = "equipments", alternate = ["equipment"])
    val equipments: List<String> = emptyList(),

    @SerializedName(value = "targetMuscles", alternate = ["target", "target_muscles"])
    val targetMuscles: List<String> = emptyList(),

    @SerializedName(value = "instructions", alternate = ["instruction"])
    val instructions: List<String> = emptyList()
)

//Per la paginació
data class ExerciseMeta(
    @SerializedName(value = "total", alternate = ["totalCount"])
    val total: Int = 0,

    @SerializedName(value = "hasNextPage", alternate = ["has_next_page", "more"])
    val hasNextPage: Boolean = false,

    @SerializedName(value = "nextCursor", alternate = ["next_cursor", "cursor"])
    val nextCursor: String? = null
)

//El que realment retorna laISS (Response)
data class ExerciseResponse(
    @SerializedName(value = "success", alternate = ["status"])
    val success: Boolean = true,

    @SerializedName(value = "meta", alternate = ["pagination", "metaData"])
    val meta: ExerciseMeta = ExerciseMeta(),

    @SerializedName(value = "data", alternate = ["exercises", "results"])
    val data: List<Exercise> = emptyList()
)
