package br.com.fiap.watchlistapi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistRepository extends JpaRepository <Watchlist, Long> {
}
