package br.com.fiap.watchlistapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/watchlists")
public class WatchlistController {

    private final WatchlistService watchlistService;

    public WatchlistController(WatchlistService watchlistService) {
        this.watchlistService = watchlistService;
    }

    @GetMapping
    public List<Watchlist> getAllWatchlists() {
        return watchlistService.getAllWatchlists();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Watchlist> getWatchlistById(@PathVariable Long id) {
        Watchlist watchlist = watchlistService.getWatchlistById(id);

        if (watchlist == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(watchlist);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Watchlist createWatchlist(@RequestBody Watchlist watchlist) {
        return watchlistService.createWatchlist(watchlist);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Watchlist> updateWatchedStatus(
            @PathVariable Long id,
            @RequestBody Watchlist watchlistRequest
    ) {
        Watchlist updatedWatchlist = watchlistService.updateWatchedStatus(id, watchlistRequest.isWatched());

        if (updatedWatchlist == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedWatchlist);
    }
}