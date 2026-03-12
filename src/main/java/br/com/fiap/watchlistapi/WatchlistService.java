package br.com.fiap.watchlistapi;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;

    public WatchlistService(WatchlistRepository watchlistRepository) {
        this.watchlistRepository = watchlistRepository;
    }

    public List<Watchlist> getAllWatchlists() {
        return watchlistRepository.findAll();
    }

    public Watchlist getWatchlistById(Long id) {
        return watchlistRepository.findById(id).orElse(null);
    }

    public Watchlist createWatchlist(Watchlist watchlist) {
        return watchlistRepository.save(watchlist);
    }

    public Watchlist updateWatchedStatus(Long id, boolean watched) {
        Watchlist watchlist = watchlistRepository.findById(id).orElse(null);

        if (watchlist == null) {
            return null;
        }

        watchlist.setWatched(watched);
        return watchlistRepository.save(watchlist);
    }
}