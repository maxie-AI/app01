package com.minigames.collection

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GameAdapter(
    private val games: List<Game>,
    private val onGameClick: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]
        holder.bind(game)
    }
    
    override fun getItemCount(): Int = games.size
    
    inner class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val gameIcon: ImageView = itemView.findViewById(R.id.gameIcon)
        private val gameTitle: TextView = itemView.findViewById(R.id.gameTitle)
        private val gameDescription: TextView = itemView.findViewById(R.id.gameDescription)
        
        fun bind(game: Game) {
            gameTitle.text = game.title
            gameDescription.text = game.description
            
            // 根据游戏ID设置不同的图标
            val iconRes = when (game.id) {
                "snake" -> R.drawable.ic_games
                "tetris" -> R.drawable.ic_games
                "breakout" -> R.drawable.ic_games
                "2048" -> R.drawable.ic_games
                "flappy_bird" -> R.drawable.ic_games
                "pacman" -> R.drawable.ic_games
                "puzzle" -> R.drawable.ic_games
                "memory" -> R.drawable.ic_games
                "jump" -> R.drawable.ic_games
                "maze" -> R.drawable.ic_games
                else -> R.drawable.ic_games
            }
            gameIcon.setImageResource(iconRes)
            
            itemView.setOnClickListener {
                onGameClick(game)
            }
        }
    }
}