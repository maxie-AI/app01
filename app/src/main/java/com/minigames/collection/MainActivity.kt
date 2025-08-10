package com.minigames.collection

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    
    private lateinit var gamesRecyclerView: RecyclerView
    private lateinit var gameAdapter: GameAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupRecyclerView()
    }
    
    private fun initViews() {
        gamesRecyclerView = findViewById(R.id.gamesRecyclerView)
    }
    
    private fun setupRecyclerView() {
        val games = getGamesList()
        gameAdapter = GameAdapter(games) { game ->
            startGameActivity(game)
        }
        
        gamesRecyclerView.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 1)
            adapter = gameAdapter
        }
    }
    
    private fun getGamesList(): List<Game> {
        return listOf(
            Game(
                id = "snake",
                title = getString(R.string.game_snake),
                description = getString(R.string.game_snake_desc),
                htmlFile = "snake.html"
            ),
            Game(
                id = "tetris",
                title = getString(R.string.game_tetris),
                description = getString(R.string.game_tetris_desc),
                htmlFile = "tetris.html"
            ),
            Game(
                id = "breakout",
                title = getString(R.string.game_breakout),
                description = getString(R.string.game_breakout_desc),
                htmlFile = "breakout.html"
            ),
            Game(
                id = "2048",
                title = getString(R.string.game_2048),
                description = getString(R.string.game_2048_desc),
                htmlFile = "2048.html"
            ),
            Game(
                id = "flappy_bird",
                title = getString(R.string.game_flappy_bird),
                description = getString(R.string.game_flappy_bird_desc),
                htmlFile = "flappy_bird.html"
            ),
            Game(
                id = "pacman",
                title = getString(R.string.game_pacman),
                description = getString(R.string.game_pacman_desc),
                htmlFile = "pacman.html"
            ),
            Game(
                id = "puzzle",
                title = getString(R.string.game_puzzle),
                description = getString(R.string.game_puzzle_desc),
                htmlFile = "puzzle.html"
            ),
            Game(
                id = "memory",
                title = getString(R.string.game_memory),
                description = getString(R.string.game_memory_desc),
                htmlFile = "memory.html"
            ),
            Game(
                id = "jump",
                title = getString(R.string.game_jump),
                description = getString(R.string.game_jump_desc),
                htmlFile = "jump.html"
            ),
            Game(
                id = "maze",
                title = getString(R.string.game_maze),
                description = getString(R.string.game_maze_desc),
                htmlFile = "maze.html"
            )
        )
    }
    
    private fun startGameActivity(game: Game) {
        val intent = Intent(this, GameActivity::class.java).apply {
            putExtra("game_title", game.title)
            putExtra("game_html", game.htmlFile)
        }
        startActivity(intent)
    }
}