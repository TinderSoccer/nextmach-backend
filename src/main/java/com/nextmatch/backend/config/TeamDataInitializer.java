package com.nextmatch.backend.config;

import com.nextmatch.backend.model.Team;
import com.nextmatch.backend.repository.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TeamDataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(TeamDataInitializer.class);
    private static final String SYSTEM_USER_ID = "NEXTMATCH";

    private final TeamRepository teamRepository;

    public TeamDataInitializer(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) {
        seedTeams();
    }

    private void seedTeams() {
        List<TeamSeed> seeds = List.of(
                new TeamSeed("Los Andes FC", "Santiago", "Intermedio", "+56 9 1111 1111", "Equipo base Ñuñoa"),
                new TeamSeed("Costa Sur", "Lima", "Avanzado", "+51 9 2222 2222", "Plantel competitivo con 10 años de trayectoria"),
                new TeamSeed("Monte Verde", "Bogotá", "Principiante", "+57 9 3333 3333", "Equipo mixto en formación"),
                new TeamSeed("Patagonia Legends", "Puerto Montt", "Avanzado", "+56 9 4444 4444", "Referentes locales del fútbol 7"),
                new TeamSeed("Altiplano United", "La Paz", "Intermedio", "+591 9 5555 5555", "Equipo altoandino enfocado en torneos relámpago")
        );

        int inserted = 0;
        for (TeamSeed seed : seeds) {
            if (teamRepository.existsByNombre(seed.nombre())) {
                continue;
            }
            Team team = new Team();
            team.setNombre(seed.nombre());
            team.setCiudad(seed.ciudad());
            team.setNivel(seed.nivel());
            team.setContacto(seed.contacto());
            team.setDescripcion(seed.descripcion());
            team.setUserId(SYSTEM_USER_ID);
            teamRepository.save(team);
            inserted++;
        }

        if (inserted > 0) {
            log.info("Seeded {} NextMatch teams", inserted);
        } else {
            log.info("NextMatch teams already exist, skipping seeding");
        }
    }

    private record TeamSeed(String nombre, String ciudad, String nivel, String contacto, String descripcion) {}
}
