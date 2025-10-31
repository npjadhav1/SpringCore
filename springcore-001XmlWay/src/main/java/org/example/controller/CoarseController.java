package org.example.controller;
import lombok.NoArgsConstructor;
import org.example.model.Coarse;
import org.example.service.CoarseService;

import java.util.List;
@NoArgsConstructor
public class CoarseController
{
    private CoarseService coarseService;

    //public setter based
    public void setCoarseService(CoarseService coarseService)
    {
        this.coarseService= coarseService;
    }
    //constructor based
    public void CoarseController(CoarseService coarseService)
    {
        this.coarseService = coarseService;
    }

    public void addCoarse(Coarse coarse) {
        coarseService.addCoarse(coarse);
    }
    public void editCoarse(Coarse coarse){
        coarseService.editCoarse(coarse);
    }
    public void deleteCoarse(Coarse coarse){
        coarseService.deleteCoarse(coarse);
    }
    public Coarse getCoarse(int id)
    {
        return coarseService.getCoarse(id);
    }
    public List<Coarse> getAllCoarses()
    {
        return coarseService.getAllCoarses();
    }
}
