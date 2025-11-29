package com.nextmatch.backend.config;

import com.nextmatch.backend.model.Field;
import com.nextmatch.backend.model.Player;
import com.nextmatch.backend.model.Reservation;
import com.nextmatch.backend.model.ReservationStatus;
import com.nextmatch.backend.model.Team;
import com.nextmatch.backend.repository.FieldRepository;
import com.nextmatch.backend.repository.PlayerRepository;
import com.nextmatch.backend.repository.ReservationRepository;
import com.nextmatch.backend.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final FieldRepository fieldRepository;
    private final ReservationRepository reservationRepository;

    public DataSeeder(
            TeamRepository teamRepository,
            PlayerRepository playerRepository,
            FieldRepository fieldRepository,
            ReservationRepository reservationRepository
    ) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
        this.fieldRepository = fieldRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void run(String... args) {
        List<Team> teams = seedTeams();
        seedPlayers(teams);
        List<Field> fields = seedFields();
        seedReservations(teams, fields);
    }

    private List<Team> seedTeams() {
        List<Team> existing = teamRepository.findAll();
        if (!existing.isEmpty()) {
            return existing;
        }

        List<Team> teams = List.of(
                new Team(null, "Los Andes FC", "Santiago", "Intermedio", "+56911111111", "Equipo base Ñuñoa", null),
                new Team(null, "Costa Sur", "Lima", "Avanzado", "+51922222222", "Plantel competitivo con 10 años de trayectoria", null),
                new Team(null, "Monte Verde", "Bogotá", "Principiante", "+5733333333", "Equipo mixto en formación", null)
        );
        return teamRepository.saveAll(teams);
    }

    private void seedPlayers(List<Team> teams) {
        if (playerRepository.count() > 0 || teams.isEmpty()) {
            return;
        }

        List<Player> players = new ArrayList<>();
        Team firstTeam = teams.get(0);
        Team secondTeam = teams.size() > 1 ? teams.get(1) : firstTeam;

        players.add(new Player(null, "Matías Soto", "matias@losandes.com", "Delantero", "Intermedio", "+56998765432", firstTeam.getId(), true));
        players.add(new Player(null, "Carlos Peña", "carlos@losandes.com", "Arquero", "Intermedio", "+56991234567", firstTeam.getId(), true));
        players.add(new Player(null, "Luis Ramírez", "luis@costasur.com", "Mediocampista", "Avanzado", "+51999887766", secondTeam.getId(), true));

        playerRepository.saveAll(players);
    }

    private List<Field> seedFields() {
        List<Field> existing = fieldRepository.findAll();
        if (!existing.isEmpty()) {
            return existing;
        }

        List<Field> fields = List.of(
                new Field(null, "Complejo Ñuñoa", "Av. Grecia 2001, Santiago", -33.4624, -70.5979, "Cancha sintética iluminada", List.of("Estacionamiento", "Vestidores")),
                new Field(null, "Estadio San Miguel", "Av. Santa Rosa 123, Lima", -12.0721, -77.0123, "Campo de césped natural", List.of("Graderías", "Snack bar"))
        );
        return fieldRepository.saveAll(fields);
    }

    private void seedReservations(List<Team> teams, List<Field> fields) {
        if (reservationRepository.count() > 0 || teams.isEmpty() || fields.isEmpty()) {
            return;
        }

        Team team = teams.get(0);
        Field field = fields.get(0);

        Reservation reservation = new Reservation(
                null,
                field.getNombre() + " - Cancha 1",
                LocalDate.now().plusDays(1),
                LocalTime.of(19, 0),
                LocalTime.of(20, 30),
                team.getId(),
                null,
                ReservationStatus.CONFIRMADA,
                "Reserva de demostración",
                field.getId()
        );

        reservationRepository.save(reservation);
    }
}
