package com.swimming.pool.customers.ui.tasks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class TaskListResponse {

    @SerializedName("success")
    @Expose
    var success: Boolean? = null

    @SerializedName("message")
    @Expose
    var message: String? = null

    @SerializedName("allTasks")
    @Expose
    var allTasks: MutableList<AllTask>? = null

    @SerializedName("todayTasks")
    @Expose
    var todayTasks: MutableList<TodayTask>? = null

    @SerializedName("upcomingTasks")
    @Expose
    var upcomingTasks: MutableList<UpcomingTask>? = null

    @SerializedName("pastTasks")
    @Expose
    var pastTasks: MutableList<PastTask>? = null

    inner class AllTask : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }

    inner class TodayTask : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }

    inner class UpcomingTask : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }
    inner class PastTask : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }
}