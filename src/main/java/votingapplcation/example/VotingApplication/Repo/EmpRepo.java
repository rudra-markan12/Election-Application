package votingapplcation.example.VotingApplication.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import votingapplcation.example.VotingApplication.Entity.EmpEntity;

@Repository
public interface EmpRepo extends JpaRepository<EmpEntity, Integer> {
    public Optional<EmpEntity> findByEname(String ename);
}