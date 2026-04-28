package ni.edu.uam.navegacionentrepantalla.navigation

@Suppress("unused")
object Routes {
    const val HOME = "home"
    const val DETAIL = "detail"
    const val DETAIL_EDIT = "detail/{profileId}"
    const val PROFILE = "profile"

    fun detailEdit(profileId: Long): String = "detail/$profileId"
}
