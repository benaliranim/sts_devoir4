package com.ranim.meubles.restcontrollers;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.ranim.meubles.dto.MeubleDTO;
import com.ranim.meubles.service.MeubleService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class MeubleRESTController {

    @Autowired
    MeubleService meubleService;

    @RequestMapping(method = RequestMethod.GET)
    public List<MeubleDTO> getAllMeubles() {
        return meubleService.getAllMeublesDTO();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public MeubleDTO getMeubleById(@PathVariable("id") Long id) {
        return meubleService.getMeubleDTO(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public MeubleDTO createMeuble(@RequestBody MeubleDTO meubleDTO) {
        return meubleService.saveMeubleDTO(meubleDTO);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public MeubleDTO updateMeuble(@RequestBody MeubleDTO meubleDTO) {
        return meubleService.updateMeubleDTO(meubleDTO);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteMeuble(@PathVariable("id") Long id) {
        meubleService.deleteMeubleById(id);
    }

    @RequestMapping(value = "/meublescat/{idCat}", method = RequestMethod.GET)
    public List<MeubleDTO> getMeublesByCatId(@PathVariable("idCat") Long idCat) {
        return meubleService.findByCategorieIdCat(idCat)
                .stream()
                .map(meubleService::convertEntityToDto)
                .collect(Collectors.toList());
    }
}