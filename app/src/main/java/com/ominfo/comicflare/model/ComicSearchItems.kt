package com.ominfo.comicflare.model


data class  ComicSearchItems(
    val comicTitle: String,
    val comicIcon : String,
    val comicEditionYear: String,
    val comicLanguage: String,
    val comicGenere : String,
    val comicPrice : String,
    val comicRating : String,
    val id : Int
) {
    override fun toString(): String {
        return "ComicSearchItems(comicTitle='$comicTitle', comicIcon='$comicIcon', comicEditionYear='$comicEditionYear', comicLanguage='$comicLanguage', comicGenere='$comicGenere', comicPrice='$comicPrice', comicRating='$comicRating')"
    }
}