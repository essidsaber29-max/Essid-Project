package tn.jobgate.rh.achat.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.jobgate.rh.achat.entities.Produit;
import tn.jobgate.rh.achat.entities.Stock;
import tn.jobgate.rh.achat.repositories.ProduitRepository;
import tn.jobgate.rh.achat.repositories.StockRepository;

@Service
public class ProduitServiceImpl implements IProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private StockRepository stockRepository;

    @Override
    public List<Produit> retrieveAllProduits() {
        return (List<Produit>) produitRepository.findAll();
    }

    @Override
    public Produit addProduit(Produit p) {
        return produitRepository.save(p);
    }

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public Produit updateProduit(Produit p) {
        return produitRepository.save(p);
    }

    @Override
    public Produit retrieveProduit(Long id) {
        return produitRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void assignProduitToStock(Long idProduit, Long idStock) {
        Produit produit = produitRepository.findById(idProduit).orElse(null);
        Stock stock = stockRepository.findById(idStock).orElse(null);
        if (produit != null && stock != null) {
            produit.setStock(stock);
            produitRepository.save(produit);
        }
    }
}
