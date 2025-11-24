package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.model.Director;
import com.AAD.ConectorMariaDB.model.Pelicula;
import com.AAD.ConectorMariaDB.model.Valoracion;
import com.AAD.ConectorMariaDB.repository.PeliculaDirectorRepository;
import com.AAD.ConectorMariaDB.repository.PeliculaRepository;
import com.AAD.ConectorMariaDB.repository.DirectorRepository;
import com.AAD.ConectorMariaDB.repository.ValoracionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    @Autowired
    private PeliculaDirectorRepository peliculaDirectorRepo;
    private DirectorRepository directorRepo;
    private final ValoracionRepository valoracionRepo;
    private final PeliculaRepository peliculaRepo;

    public DashboardController(ValoracionRepository valoracionRepo,
                               PeliculaRepository peliculaRepo,
                               DirectorRepository directorRepo) {
        this.valoracionRepo = valoracionRepo;
        this.peliculaRepo = peliculaRepo;
        this.directorRepo = directorRepo;
    }

    @GetMapping("/promedioValoraciones")
    public String promedioValoraciones(Model model) {

        Map<Integer, Map.Entry<String, Double>> promedioValoraciones = valoracionRepo.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Valoracion::getIdPelicula,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                lista -> {
                                    Integer idPelicula = lista.get(0).getIdPelicula();
                                    Double promedio = lista.stream()
                                            .collect(Collectors.averagingDouble(Valoracion::getPuntuacion));
                                    String nombre = peliculaRepo.findById(idPelicula)
                                            .map(Pelicula::getTitulo)
                                            .orElse("Desconocida");
                                    return Map.entry(nombre, promedio);
                                }
                        )
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey()) // ordena por id de película
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b) -> a,
                        LinkedHashMap::new
                ));

        model.addAttribute("promedioValoraciones", promedioValoraciones);

        return "promedioValoraciones";
    }


    @GetMapping("/peliculasPorDirector")
    public String peliculasPorDirector(Model model) {


        Map<Integer, Map.Entry<String, Long>> peliculasPorDirector = peliculaDirectorRepo.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        pd -> pd.getId().getIdDirector(),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                lista -> {
                                    Integer idDirector = lista.get(0).getId().getIdDirector();
                                    Long cantidad = (long) lista.size();
                                    String nombre = directorRepo.findById(idDirector)
                                            .map(Director::getNombre)
                                            .orElse("Desconocido");
                                    return Map.entry(nombre, cantidad);
                                }
                        )
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        model.addAttribute("peliculasPorDirector", peliculasPorDirector);

        return "peliculasPorDirector";
    }
}
