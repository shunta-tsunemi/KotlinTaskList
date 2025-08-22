package jp.techacademy.shunta.taskapp

import java.io.Serializable
import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey

open class Task: RealmObject,Serializable {
    @PrimaryKey
    var id = 0
    
    var title = ""
    var contents = ""
    var date = ""
    var category = ""
}