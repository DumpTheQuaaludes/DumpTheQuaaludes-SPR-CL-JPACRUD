package Lab.Service;

import Lab.Model.Store;
import Lab.Repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public class StoreService {
    StoreRepository storeRepository;
    @Autowired
    public StoreService(StoreRepository storeRepository){
        this.storeRepository = storeRepository;
    }
    
    /**
     * @param store a transient store
     * @return the persisted store
     */
    
    public Store persistStore(Store store){
        return this.storeRepository.save(store);
    }
    /**
     * @return all store entities
     */
    public List<Store> getAllStores(){
        return storeRepository.findAll();
    }
    /**
     *
     * @param id id of store entity
     * @return a store entity
     */
    public Store getStoreById(long id){
        return storeRepository.findById(id).orElse(null);
    }
    /**
     */
    public void deleteStore(long id){
        storeRepository.deleteById(id);
    }
    /**
     * TODO: given an id and some replacement data for a store, overwrite the data of an existing store,
     * and return the updated store.
     * @return the updated store entity
     */
    public Store updateStore(long id, Store replacement){
        Optional<Store> optionalStore = storeRepository.findById(id);
        if(optionalStore.isPresent())
        {
            Store store = optionalStore.get();
            store.setName(replacement.getName());
            store.setAddress(replacement.getAddress());
            storeRepository.save(store);
            return store;
        }

        return null;
    }

}
