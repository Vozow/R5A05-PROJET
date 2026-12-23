package fr.ilyas.baskip.config;

import fr.ilyas.baskip.model.AppUser;
import fr.ilyas.baskip.model.Match;
import fr.ilyas.baskip.model.MatchAssignment;
import fr.ilyas.baskip.model.MatchStatus;
import fr.ilyas.baskip.model.Player;
import fr.ilyas.baskip.model.PlayerPosition;
import fr.ilyas.baskip.model.PlayerStatus;
import fr.ilyas.baskip.model.UserRole;
import fr.ilyas.baskip.repository.AppUserRepository;
import fr.ilyas.baskip.repository.MatchAssignmentRepository;
import fr.ilyas.baskip.repository.MatchRepository;
import fr.ilyas.baskip.repository.PlayerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    /*
     *Intialisation de donnée pour les tests
     */


    @Bean
    public CommandLineRunner initData(AppUserRepository userRepository, PlayerRepository playerRepository,
                                      MatchRepository matchRepository, MatchAssignmentRepository assignmentRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            createIfAbsent(userRepository, passwordEncoder, "admin", "admin", UserRole.ADMIN);
            createIfAbsent(userRepository, passwordEncoder, "user", "user", UserRole.USER);
            createPlayersIfEmpty(playerRepository);
            createMatchesIfEmpty(playerRepository, matchRepository, assignmentRepository);
        };
    }

    private void createIfAbsent(AppUserRepository repo, PasswordEncoder encoder,
                                String username, String rawPassword, UserRole role) {
        if (repo.findByUsername(username) == null) {
            repo.save(new AppUser(null, username, encoder.encode(rawPassword), role));
        }
    }

    private void createPlayersIfEmpty(PlayerRepository playerRepository) {
        if (playerRepository.count() > 0) {
            return;
        }

        playerRepository.saveAll(List.of(
                new Player(null, "Dupont", "Jean", 12345, 78.5, LocalDate.of(1998, 6, 15), 1.82, PlayerStatus.ACTIVE),
                new Player(null, "Martin", "Lucas", 23456, 84.0, LocalDate.of(1999, 11, 2), 1.90, PlayerStatus.ACTIVE),
                new Player(null, "Bernard", "Pierre", 34567, 104.0, LocalDate.of(1996, 1, 27), 2.06, PlayerStatus.INJURED),
                new Player(null, "Moreau", "Hugo", 45678, 91.5, LocalDate.of(2001, 3, 8), 1.98, PlayerStatus.ACTIVE),
                new Player(null, "Diallo", "Mamadou", 56789, 98.0, LocalDate.of(2000, 9, 21), 2.03, PlayerStatus.ACTIVE),
                new Player(null, "Garcia", "Mathis", 67890, 76.0, LocalDate.of(2004, 5, 12), 1.80, PlayerStatus.ACTIVE),
                new Player(null, "Petit", "Antoine", 78901, 82.5, LocalDate.of(2002, 12, 30), 1.88, PlayerStatus.SUSPENDED),
                new Player(null, "Benali", "Karim", 89012, 89.0, LocalDate.of(1997, 7, 4), 1.96, PlayerStatus.ACTIVE),
                new Player(null, "Lefebvre", "Nathan", 90123, 96.5, LocalDate.of(2003, 2, 17), 2.01, PlayerStatus.ABSENT),
                new Player(null, "Traore", "Ibrahim", 91234, 108.0, LocalDate.of(1995, 10, 9), 2.10, PlayerStatus.ACTIVE)
        ));
    }

    private void createMatchesIfEmpty(PlayerRepository playerRepository, MatchRepository matchRepository,
                                      MatchAssignmentRepository assignmentRepository) {
        List<Player> players = playerRepository.findAll();
        if (matchRepository.count() > 0 || players.size() < 4) {
            return;
        }

        Player dupont = players.get(0);
        Player martin = players.get(1);
        Player bernard = players.get(2);
        Player moreau = players.get(3);
        LocalDateTime today = LocalDate.now().atStartOfDay();

        Match tigers = matchRepository.save(new Match(null, today.minusDays(21).withHour(15), "Tigers", true, 78, 65, "Stade Municipal", MatchStatus.FINISHED));
        Match eagles = matchRepository.save(new Match(null, today.minusDays(7).withHour(20), "Eagles", false, 70, 74, "Palais des Sports", MatchStatus.FINISHED));
        Match lions = matchRepository.save(new Match(null, today.plusDays(7).withHour(18).withMinute(30), "Lions", false, null, null, "Gymnase Central", MatchStatus.PREPARATION));
        matchRepository.save(new Match(null, today.plusDays(21).withHour(16), "Panthers", true, null, null, "Stade Municipal", MatchStatus.WAITING));

        assignmentRepository.saveAll(List.of(
                new MatchAssignment(null, dupont, tigers, PlayerPosition.POINT_GUARD, false, 15.5),
                new MatchAssignment(null, martin, tigers, PlayerPosition.SHOOTING_GUARD, false, 13.0),
                new MatchAssignment(null, bernard, tigers, PlayerPosition.CENTER, false, 14.0),
                new MatchAssignment(null, moreau, tigers, PlayerPosition.SMALL_FORWARD, true, 11.5),

                new MatchAssignment(null, dupont, eagles, PlayerPosition.POINT_GUARD, false, 12.0),
                new MatchAssignment(null, martin, eagles, PlayerPosition.SHOOTING_GUARD, true, 10.5),
                new MatchAssignment(null, moreau, eagles, PlayerPosition.SMALL_FORWARD, false, null),

                new MatchAssignment(null, dupont, lions, PlayerPosition.POINT_GUARD, false, null),
                new MatchAssignment(null, martin, lions, PlayerPosition.SHOOTING_GUARD, false, null)
        ));
    }
}
