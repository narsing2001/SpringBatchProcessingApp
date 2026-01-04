package in.sp.main.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;
import in.sp.main.entities.User;
import in.sp.main.util.HibernateUtil;

@Repository  //important:marks as spring bean
public class UserDaoImpl implements Userdao {

	@Override
	public void save(User user) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction txn=session.beginTransaction();
		  session.persist(user);
	    txn.commit();
	    session.close();
	}

	@Override
	public User getById(Long id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		User user=session.find(User.class, id);
		return user;
	}

	@Override
	public void update(User user) {
	 Session session=HibernateUtil.getSessionFactory().openSession();
	 Transaction txn=session.beginTransaction();
	  session.merge(user);
	 txn.commit();
	 session.close();
	 
		
	}

	@Override
	public void delete(User user) {
		   Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction txn = session.beginTransaction();
	         session.remove(user);
	        txn.commit();
	        session.close();
		
	}
	
	@Override
	public void saveUsersInBatch(List<User> users) {
	    var session = HibernateUtil.getSessionFactory().openSession();
	    Transaction txn = session.beginTransaction();
	    int batchSize = 10;

	    for (int i = 0; i < users.size(); i++) {
	        session.persist(users.get(i));

	        if (i > 0 && i % batchSize == 0) {
	            session.flush();
	            session.clear();
	        }
	    }
	    txn.commit();  // commit transaction
	    session.close();  // close session
	}
	
	   @Override
	    public void updateUsersInBatch(List<User> users) {
		    var session = HibernateUtil.getSessionFactory().openSession();
		    Transaction txn = session.beginTransaction();
	        int batchSize = 10;

	        for (int i = 0; i < users.size(); i++) {
	            session.merge(users.get(i));
	            if (i > 0 && i % batchSize == 0) {
	                session.flush();
	                session.clear();
	            }
	        }
	        txn.commit();  // commit transaction
		    session.close();  // close session
	    }
	   
	   @Override
	   public List<Long> findMissingId() {
	       try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	           String sql = """
	               SELECT gs.possible_id
	               FROM generate_series(1, (SELECT COALESCE(MAX(id),0) FROM user1)) AS gs(possible_id)
	               LEFT JOIN user1 u ON gs.possible_id = u.id
	               WHERE u.id IS NULL
	               ORDER BY gs.possible_id
	           """;

	           // Use Long.class as the result type
	           List<Long> missingIds = session.createNativeQuery(sql, Long.class).getResultList();

	           return missingIds;
	       }
	   }
	   
	   @Override
	   public void updateSequence() {
	       try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	           session.createNativeQuery(
	               "SELECT setval('user_sequence', (SELECT COALESCE(MAX(id),0) FROM user1))",Long.class
	           ).getSingleResult();
	       }
	   }
	   
	   @Override
	   public List<User> getAllUsers() {
	       try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	           return session.createQuery("FROM User", User.class).getResultList();
	       }
	   }


	 
}



/*
 @Repository
@Transactional
public class UserDaoImpl implements Userdao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(User user) {
        sessionFactory.getCurrentSession().persist(user);
    }

    @Override
    public User getById(Long id) {
        return sessionFactory.getCurrentSession().find(User.class, id);
    }

    @Override
    public void update(User user) {
        sessionFactory.getCurrentSession().merge(user);
    }

    @Override
    public void delete(User user) {
        sessionFactory.getCurrentSession().remove(user);
    }

    @Override
    public void saveUsersInBatch(List<User> users) {
        var session = sessionFactory.getCurrentSession();
        int batchSize = 50;

        for (int i = 0; i < users.size(); i++) {
            session.persist(users.get(i));

            if (i > 0 && i % batchSize == 0) {
                session.flush();
                session.clear();
            }
        }
    }
}
==================================================================================================================================
select * from user1;
drop table user1;
-- Drop old sequence if exists
DROP SEQUENCE IF EXISTS user_sequence;

-- Create sequence with increment = 10
CREATE SEQUENCE user_sequence
START WITH 1
INCREMENT BY 10;

SELECT * FROM user_sequence;

SELECT generate_series(1, (SELECT MAX(id) FROM user1)) AS possible_id
EXCEPT
SELECT id FROM user1
ORDER BY possible_id;
 
  */
