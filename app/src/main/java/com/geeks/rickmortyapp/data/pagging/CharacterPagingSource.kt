package com.geeks.rickmortyapp.data.pagging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.geeks.rickmortyapp.data.api.RickAndMortyApi
import com.geeks.rickmortyapp.data.mapper.CharacterMapper
import com.geeks.rickmortyapp.domain.model.Character


class CharacterPagingSource(
    private val api: RickAndMortyApi
) : PagingSource<Int, Character>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        return try {
            val page = params.key ?: 1
            val response = api.getAllCharacters(page)
            val characters = CharacterMapper.mapList(response.results)

            LoadResult.Page(
                data = characters,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.info.next != null) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? {
        return state.anchorPosition
    }
}
