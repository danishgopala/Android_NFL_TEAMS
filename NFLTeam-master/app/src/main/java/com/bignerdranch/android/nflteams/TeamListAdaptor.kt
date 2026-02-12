package com.bignerdranch.android.nflteams

import android.view.LayoutInflater
import android.view.SurfaceHolder
import com.bignerdranch.android.nflteams.databinding.ListItemTeamBinding

class TeamList (val binding: ListItemTeamBinding): RecyclerView.ViewHolder(binding.root)(
    fun bind(team: NFL_Team){
        binding.NFL_TeamNames.text = team.name
        binding.NFL_TeamStadium.text = team.stadium
    }
    val binding: ListItemTeamBinding = TODO()
){

}
class CrimeListAdapter(
    private val teams: List<NFL_Team>
):RecyclerView.Adpater<TeamList>(){
    override fun onCreateViewHolder(): Int {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ListItemTeamBinding.inflate(inflater,parent,false)
        return TeamList(binding)
    }
    override fun onBindViewHolder(holder: TeamListAdaptor,position: Int){
        val teams = NFL_Team[position];
        holder.bind(teams)
    }
    override fun getItemCount() = teams.size
}