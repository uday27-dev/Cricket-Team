package com.example.player.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.player.service.PlayerJpaService;
import java.util.*;
import com.example.player.model.*;


@RestController
public class PlayerController{

    @Autowired
    public PlayerJpaService playerJpaService;

    @GetMapping("/players")
    public ArrayList<Player> getPlayers(){
        return playerJpaService.getPlayers();
    }

    @PostMapping("/players")
    public Player addPlayer(@RequestBody Player player){
        return playerJpaService.addPlayer(player);
    }

    @GetMapping("/players/{playerId}")
    public Player getPlayerById(@PathVariable("playerId") int playerId){
        return playerJpaService.getPlayerById(playerId);
    }

    @PutMapping("/players/{playerId}")
    public Player updatePlayer(@PathVariable("playerId") int playerId, @RequestBody Player player){
        return playerJpaService.updatePlayer(playerId, player);
    }

    @DeleteMapping("players/{playerId}")
    public void deletePlayer(@PathVariable("playerId") int playerId){
        playerJpaService.deletePlayer(playerId);
    }

}



/*
 * 
 * You can use the following import statemets
 * 
 * import org.springframework.web.bind.annotation.*;
 * import java.util.*;
 * import org.springframework.beans.factory.annotation.Autowired;
 * 
 */

// Write your code here

//ccbp submit JSBCPOWYYM