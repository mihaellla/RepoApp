package com.example.repoapp.views.screen

import com.example.repoapp.repository.GithubRepository
import com.example.repoapp.repository.model.RepoModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import java.security.acl.Owner

@OptIn(ExperimentalCoroutinesApi::class)
class RepoViewModelTest {

    private val githubRepository: GithubRepository = mockk()
    private lateinit var viewModel: RepoViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())
        viewModel = RepoViewModel(githubRepository)
    }

    @Test
    fun `fetchRepos should update repos state flow`() = runTest {
        val fakeRepos = listOf(
            RepoModel("Repo1", "Desc1", 5),
            RepoModel("Repo2", "Desc2", 10)
        )

        coEvery { githubRepository.getUserRepos("user1") } returns flowOf(fakeRepos)

        viewModel.fetchRepos("user1")

        advanceUntilIdle()

        assertEquals(fakeRepos, viewModel.repos.value)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}