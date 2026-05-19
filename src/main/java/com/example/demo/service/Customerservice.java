⚙️ 3. SERVICES
Customerservice
@Service
public class Customerservice {

    @Autowired
    private Customerrepository repo;

    public Customer save(Customer c) {
        return repo.save(c);
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }
}
Restaurantservice
@Service
public class Restaurantservice {

    @Autowired
    private Restaurantrepository repo;

    public Restaurant save(Restaurant r) {
        return repo.save(r);
    }

    public List<Restaurant> getAll() {
        return repo.findAll();
    }

    public Restaurant getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}