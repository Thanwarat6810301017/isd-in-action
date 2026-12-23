package tacos.data;

import org.springframework.data.repository.CrudRepository;
<<<<<<< HEAD

import tacos.Taco;

public interface TacoRepository 
         extends CrudRepository<Taco, Long> {

}
=======
import org.springframework.data.repository.PagingAndSortingRepository;
import tacos.Taco;

public interface TacoRepository
        extends CrudRepository<Taco, Long>, PagingAndSortingRepository<Taco, Long> {
}
>>>>>>> origin/tacocloud-data
