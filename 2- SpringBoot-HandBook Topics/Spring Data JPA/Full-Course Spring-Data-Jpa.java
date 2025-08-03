
objective  

   - introduction to JPA 
   - Knowing the FetchType , GenerationType ,  Cascade
   - Knowiing  Entity Lifecycle
   - Essential JPA Annotations in an Entity Class
   - JpaRepository CURD Method 
   - Query Lookup / Derived Queries
   -  Named Query 
   -  @Query  
   -  Pagination and Sorting using Spring Data JPA in a Spring Boot
   -  Projections
   - Transactional
   - JPA Auditing 
   - Hibernate Validators
   
   
1- Spring Data JPA 
    -CrudRepository:It offers standardcreate, read, update,anddeleteIt contains method likefindOne(), findAll(), save(), delete(),
	
    -PagingAndSortingRepository:It extends theCrudRepositoryand adds the findAllmethods. It allows us tosortandretrievethe data in a paginated way.
	
    -JpaRepository:It extends the both repository CrudRepositoryand PagingAndSortingRepository. It adds the JPA-specific methods,
	         likeflush()to trigger a flush on   the persistence context.
			 
			 

2- 
  GenerationType.AUTO: Hibernate selects the generation strategy based on the used dialect,
  GenerationType.IDENTITY: Hibernate relies on an auto-incremented database column to generate the primary key,
  GenerationType.SEQUENCE: Hibernate requests the primary key value from a database sequence,
  GenerationType.TABLE: Hibernate uses a database table to simulate a sequence
  
  
  
 3- 
 Entity Lifecycle Model in JPA & Hibernate
    New:The entity hasn’t been persisted yet, so it doesn’t represent any database record.
	Managed: All entity objects attached to the current persistence context are in the lifecycle statemanaged.
	Detached: An entity gets detached when you close the persistence context.
	Removed: When you call the remove method on yourEntityManager, the mapped database record doesn’t get removed immediately. 
	      The entity object only changes its lifecycle state toremoved.
		 
		 
 4- 		  
| Cascade Type | Description                                                                  |
| ------------ | ---------------------------------------------------------------------------- |
| `PERSIST`    | When you save the parent (`persist`), the child is also saved automatically. |
| `MERGE`      | When you update the parent (`merge`), changes in the child are also updated. |
| `REMOVE`     | When you delete the parent, the child is also deleted.                       |
| `REFRESH`    | Re-reads the state from the DB for both parent and child.                    |
| `DETACH`     | Detaches both parent and child from the persistence context.                 |
| `ALL`        | Applies all of the above.                                                    |


  5-
     JPA Fetch Type
	 
	 | Fetch Type | Description                                                                |
| ---------- | -------------------------------------------------------------------------- |
| `EAGER`    | Loads the related entity **immediately** with the parent.                  |
| `LAZY`     | Loads the related entity **only when accessed** (on demand / when needed). |


- Egager : mean get the detail object in same Query   With Join
- Lazy : Mean generate sperated query for detailed object

			| Relationship Type | Default Fetch Type |
			| ----------------- | ------------------ |
			| `@OneToOne`       | `EAGER`            |
			| `@ManyToOne`      | `EAGER`            |
			| `@OneToMany`      | `LAZY`             |
			| `@ManyToMany`     | `LAZY`             |





6-    Essential JPA Annotations in an Entity Class

| Annotation                                             | Purpose                                                             |
| ------------------------------------------------------ | ------------------------------------------------------------------- |
| `@Entity`                                              | Marks the class as a JPA entity (mapped to a table).                |
| `@Table(name = "...")`                                 | (Optional) Specifies the table name (if different from class name). |
| `@Id`                                                  | Marks the **primary key** field.                                    |
| `@GeneratedValue`                                      | Specifies how the primary key is generated (e.g., auto-increment).  |
| `@Column(name = "...")`                                | Maps a field to a specific column (optional if name is same).       |
| `@OneToOne`, `@OneToMany`, `@ManyToOne`, `@ManyToMany` | Defines relationships between entities.                             |
| `@JoinColumn`                                          | Specifies the foreign key column.                                   |
| `@Enumerated`                                          | Used for Enum types (e.g., STRING or ORDINAL).                      |
| `@Lob`                                                 | Maps large objects (e.g., text, byte\[]).                           |
| `@Transient`                                           | Ignores the field in persistence (not saved in DB).                 |
| `@Embedded` / `@Embeddable`                            | For embedded value types (reusable field groups).                   |
| `@Version`                                             | For optimistic locking (concurrency control).                       |


@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	  // sequence
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
    @SequenceGenerator(name = "emp_seq", sequenceName = "employee_seq", allocationSize = 1)
    private Long id;

    @Column(name = "full_name")
    private String name;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Order> orders;

    @Transient
    private int tempCalculation;
}



- 
                    ----- when laod Master Table Read Details -------------------
1- One to One  
    used in Master table and Get Object from Other Table 
	this will create FK relation in DB 
	which main if we get row from master Table Go to get Detail row for this Table 
	
	@OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "instructor_detail_id")  // this will create new colum in table and make FK relation
    private InstructorDetail instructorDetail;

       [
    {
        "id": 4,
        "firstName": "mk ",
        "lastName": "BH",
        "instructorDetail": {
            "id": 1,
            "youtubeChannel": "youtube",
            "hobby": "praying"
        }
    }
]
VERY VERY VERY Important Notes

Cascade Types   ( responsibe for the relation between the maste and details tables )
		PERSIST ....>  If entity is persisted / saved, related entity will also be persisted
		REMOVE  ....> If entity is removed / deleted, related entity will also be deleted
		REFRESH ....> If entity is refreshed, related entity will also be refreshed
		DETACH ....> If entity is detached (not associated w/ session), then related entity will also be detached
		MERGE ....> If entity is merged, then related entity will also be merged
		ALL    ....> All of above cascade types
 you must with each Mapping Anniotation decide what the Cascade you want to use .
 
 
		
Fetch Types: Eager vs Lazy Loading
	• When we fetch / retrieve data, should we retrieve EVERYTHING?
	• Eager will retrieve everything
	• Lazy will retrieve on request   ( Lazy loading will load the main entity first)
	
	
	 
	------------------------ When Read Detail Row and Need to Get the Master Row  Bi- Direction   -------------
	
	i need if get the detail row read the master Row 
	i mean if i get the instructor Detail need also to get the instructor info 
	so we will make this relation on the Detail table as we need to back the Object from the master Row 
	
	
	  @OneToOne(mappedBy = "instructorDetail")  ///  instructorDetail is the namve of property in Master Tabel 
                                                 ///	  becasue it contain the FK and so through it we can get the id of master
        private Instructor instructor;
		
		
		[
    {
        "id": 4,
        "youtubeChannel": "youtube",
        "hobby": "praying Tsb7a",
        "instructor": {                                         ......... the Master Row 
            "id": 6,
            "firstName": "RTs ",
            "lastName": "AD"
        }
    }
]
    - kindly note if yoy need to remove the detail without remove the master row 
	   /// this not include the casecade.Type Delete it mean when we delete instructor details will not remove from instructor
    @OneToOne(mappedBy = "instructorDetails",cascade = {CascadeType.DETACH ,CascadeType.MERGE, CascadeType.PERSIST,CascadeType.REFRESH})
    private Instructor instructor;



kindly note when i call to get detail it enter me in infinte Loop becasue he got the instructor Object and inside instructor Object load the Instructor Detail which inside the 
the detail instructor so i back to instructor Class and Mark the instructorDetail @jsonignore
	
	
	-------------------------------- One to Many ---------------------------
					   
	instructor Vs Course
	instructor >>> have many course 
	
	
	so in Cousre Entity 
	
	  @Entity
  @Table(name="course")
 public class Course {
…
		@ManyToOne
		@JoinColumn(name="instructor_id")
		  private Instructor instructor;
		
		
		
	- and in instructor Class we cas say    ( instructor have many Course  " one to many " )
	
	@OneToMany(mappedBy="instructor")                       //// where keyword is the same Course entity

	    private List<Course> courses;
		
		
	+ Its working well but it enter to loop when load instructor load course and course load instructor .....  so we use @jsonigonre 
	- we know about
	
	How to Avoid the Infinite Loop While Returning Instructor Details
		You can solve this issue by using a combination of the following strategies:

		Use DTOs (Data Transfer Objects) to control the data returned by your API.
		Use @JsonManagedReference and @JsonBackReference for proper serialization.
		Lazy Loading: Make sure that your instructor information is loaded only when needed (e.g., by using @ManyToOne(fetch = FetchType.LAZY)), and not when the entire entity is fetched.
		
		
		[
    {
        "id": 4,
        "youtubeChannel": "youtube",
        "hobby": "praying Tsb7a",
        "instructor": {
            "id": 6,
            "firstName": "RTs ",
            "lastName": "AD",
            "courses": [                        /// May 
                {
                    "id": 1,
                    "title": "spring"
                },
                {
                    "id": 2,
                    "title": "Java"
                },
                {
                    "id": 3,
                    "title": "Oop"
                }
            ]
        }
    }
]         ------------------------------------------------    Many to Many     --------------------------

    student >> can have many course
	course  >>> have many student 
	
	
so if get student i need to get list of his course 
   if get the course i need to get list of student 
   
   
   in case our relation is Many to Many so we neet Third table contain FK from each table
   
   CREATE TABLE `course_student` (
…
			CONSTRAINT `FK_COURSE_05`
			FOREIGN KEY (`course_id`)
			REFERENCES `course` (`id`),
			CONSTRAINT `FK_STUDENT`
			FOREIGN KEY (`student_id`)
			REFERENCES `student` (`id`)
			…
);



- lets Start 

- Cousrse Entity have Many Student

   @ManyToMany
		@JoinTable(
		name="course_student",                ..... > table exist in DB
		joinColumns=@JoinColumn(name="course_id"),  .....>> FK for Course 
		inverseJoinColumns=@JoinColumn(name="student_id")
		)
         private List<StudentEntity> students
		 
		 
		 
		 
		 {
    "id": 1,               // cours Master
    "title": "spring",
    "students": [               /// Student Detail
        {
            "id": 1,
            "firstName": "mina",
            "lastName": "sevo"
        },
        {
            "id": 2,
            "firstName": "marco",
            "lastName": "samy"
        }
    ]
}


- in Student 


 @ManyToMany
		@JoinTable(
		name="course_student",                ..... > table exist in DB
		joinColumns=@JoinColumn(student_id),  .....>> FK for Id of this entity
		inverseJoinColumns=@JoinColumn(name="course_id")
		)
         private List<Student> students
		 
		 
		 
 {
        "id": 2,
        "firstName": "marco",
        "lastName": "samy",
        "courses": [                    /// course as details
            {
                "id": 1,
                "title": "spring"
            },
            {
                "id": 2,
                "title": "Java"
            }
        ]
    }
	
	
	notes:
	@joinColum ..> use to create new colum in the  ( Table)  based the entity class 
	                if i write @joinColum(name="xe") in class Student >>>> hibernate will create new Colum in Table student with name xe and make it FK for the Master 
	@JoinTable ..> use to create new table with the two FK colum based the name you want 
	
	   name >> to name the thing you want based the annioation you used 
	           for Example if i use it whth @joinColum(name="book_id)  to rename the colum 
			                                 @JoinTable(name="Books") to name the new table you create with books
											 
											 
							









7- Here are the main CRUD methods provided by JpaRepository in Spring Data JPa
تعمل تلقائياً بدون تنفيذ SQL يدوي 
| Method                  | Description                                       |
| ----------------------- | ------------------------------------------------- |
| `save(S entity)`        | Saves a new entity or updates it if it exists.    |
| `findById(ID id)`       | Finds an entity by its ID. Returns an `Optional`. |
| `findAll()`             | Returns a list of all entities.                   |
| `deleteById(ID id)`     | Deletes an entity by its ID.                      |
| `delete(Entity entity)` | Deletes the given entity.                         |
| `deleteAll()`           | Deletes all records in the table.                 |
| `existsById(ID id)`     | Checks if an entity with the given ID exists.     |
| `count()`               | Returns the number of records in the table.       |



	employeeRepository.save(new Employee("John", "Developer"));
	employeeRepository.findById(1L);
	employeeRepository.findAll();
	employeeRepository.deleteById(1L);
	
	


8- Query Lookup / Derived Queries 
    The JPA module supports defining a [ query manually as a String ] or having it being derived from the Method Name.
	Spring ينشي SQL أو JPQL تلقائياً من اسم الدالة مثل:
 Why Use Derived Queries?
	Clean and easy to write

	No need for manual SQL or JPQL

	Auto-generated at runtime by Spring
	
	| Method Name                          | What it does                |
	| ------------------------------------ | --------------------------- |
	| `findByName(String name)`            | `WHERE name = ?`            |
	| `findByEmail(String email)`          | `WHERE email = ?`           |
	| `findByAgeGreaterThan(int age)`      | `WHERE age > ?`             |
	| `findByAgeBetween(int min, int max)` | `WHERE age BETWEEN ? AND ?` |
	| `findByEmailIsNull()`                | `WHERE email IS NULL`       |


   
		   findByNameAndAge(String name, int age) // WHERE name = ? AND age = ?
		   findByNameOrAge(String name, int age)  // WHERE name = ? OR age = ?
		   findByNameContaining("a")       // LIKE '%a%'
		   findByEmailStartingWith("a")    // LIKE 'a%'
		   findByEmailEndingWith(".com")   // LIKE '%.com'
		   findTop3ByOrderByAgeDesc()      // Top 3 users ordered by age descending
		   findFirstByOrderByNameAsc()     // First user by name ascending

   https://www.javaguides.net/2018/11/spring-data-jpa-query-creation-from-method-names.html

2- JPA Named Queries and Named Native Queries ON ENTITY LEVEL  [ @NamedQuery , @NamedNativeQuery ]
     Named queries (@NamedQuery, @NamedNativeQuery) must be defined in the entity class.

	1- define named Query where we writr the[ name of Class  ]

	   @Entity
		@NamedQuery(
			name = "User.findByName",
			query = "SELECT u FROM User u WHERE u.name = :name"
		)
		public class User {
			@Id
			private Long id;
			private String name;
		}
		
		
	 @Query(name = "User.findByName")
	List<User> findByName(@Param("name") String name);

		It means:
		You're telling JPA to use a named query with the name "User.findByName". So JPA will look for a query defined in the User entity like this:



	2-   using NamedNativeQuery  " write pure sql "
		@Entity
		@NamedNativeQuery(
			name = "User.findByEmail",
			query = "SELECT * FROM users WHERE email = :email",
			resultClass = User.class
		)
		public class User {
			@Id
			private Long id;
			private String name;
			private String email;
		}
		
		
		@Query(name = "User.findByEmail", nativeQuery = true)
		User findByEmail(@Param("email") String email);
		
		


2-  @Query() – Method-Level Custom Query   &&  @Param(" ")
    
	-  JPQL Example:
			@Query("SELECT u FROM User u WHERE u.name = :name")
			List<User> findUsersByName(@Param("name") String name);
			
	
    -Native SQL Example:
		@Query(value = "SELECT * FROM users WHERE name = :name", nativeQuery = true)
		List<User> findUsersByNameNative(@Param("name") String name);




- 
  Pagination and Sorting using Spring Data JPA in a Spring Boot
  
 1- Working with pagination    
		 
		   - Repo >> must return Page<> 
		   
						 Page<User> findByAgeGreaterThan(int age, Pageable pageable);
						 
		   - Services 
		   
			   public Page<User> getUsersAboveAge(int age, int page, int size) {
					Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
					return userRepository.findByAgeGreaterThan(age, pageable);
				}
				
		  - Controller 
				 @GetMapping("/above-age")
				public Page<User> getUsersAboveAge( @RequestParam int age,  
					@RequestParam(defaultValue = "0") int page ,@RequestParam(defaultValue = "5") int size) {

					return userService.getUsersAboveAge(age, page, size);
				}
				
		   CAlll : GET /users/above-age?age=25&page=0&size=5
		   
		   
   2- Working with Sorting 
   
   
       public Page<User> getUsersPaginatedSorted(int page, int size, String sortField, String direction) {
					Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending()
																   : Sort.by(sortField).descending();
					Pageable pageable = PageRequest.of(page, size, sort);
        return userRepository.findAll(pageable);
    }
	
	
      @GetMapping
    public Page<User> getAllUsers(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String sortDir) {

        return userService.getUsersPaginatedSorted(page, size, sortBy, sortDir);
    }
	
		GET /users?page=0&size=10&sortBy=name&sortDir=desc




- Projections:
            Projections allow you to fetch only specific fields from the database instead of the whole entity.
   ways of Projection :
        1. Interface-based Projection   [ Closed Projection , Open projection ] 
		2- Class-based (DTO) Projection
		
		
	
  1. Interface-based Projection   [ Closed Projection , Open projection ]  by creating getting method with name of field which will return
         and return the interface 
	
	 public interface UserView {
		String getName();
		String getEmail();
	  @Value("#{target.firstName + ' ' + target.lastName}")          /// open projection
       String getFullName();
     }
	 
	  
	 public interface UserRepository extends JpaRepository<User, Long> {
			List<UserView> findByAgeGreaterThan(int age);
	}
	
	
	
		@Query(value = "select (select count(*) from hr_departments) deptCount,"
				+ " (select count(*) from hr_employees) empCount,"
				+ " (select count(*) from sec_users ) userCount"
				, nativeQuery = true)
        	HRStatisticProjection getHRStatistic ();
	
	
	
	2- using DTO class to define which filed to be returned 
	
		public class UserDTO {
			private String name;
			private String email;

			public UserDTO(String name, String email) {
				this.name = name;
				this.email = email;
			}
		}


	@Query("SELECT new com.example.dto.UserDTO(u.name, u.email) FROM User u WHERE u.age > :age")
	List<UserDTO> getUsersAboveAge(@Param("age") int age);
	
	
	
	
	
-  Transactional :    @Transactional can be used on Repository or Services  

  @Transactional is used to manage transactions automatically in Spring. It ensures that:
			all the code inside the method runs in one transaction,
				if an exception occurs, everything is rolled back,
                otherwise, it is committed to the database.


	
	- using with normal method  
	
		 @Transactional
		public void createUser(User user) {
			userRepository.save(user);
			emailService.sendWelcomeEmail(user.getEmail());
		}
		
		
		
	can we write Transaction with  queries     
	  
	     @Modifying
         @Transactional
        @Query("UPDATE User u SET u.active = false WHERE u.lastLogin < :date")
       int deactivateOldUsers(@Param("date") LocalDate date);
	   
	   
	  notes : 
	     1- @Modifying: بنستخدمها مع @Query لو كنا بنكتب update/delete/insert بدل ما نسترجع بيانات.
		 
		 2- @Modifying(clearAutomatically = true, flushAutomatically = true) 
		 
		 ✅ clearAutomatically = true
               معناها: بعد تنفيذ الكويري، بيتم مسح الكاش (persistence context) تلقائيًا.

               الهدف: علشان لو عملت update/delete مباشرة من الكويري، الكاش المحلي (اللي فيه الكيانات المحملة من قبل) ما يكونش فيه بيانات قديمة أو متضاربة.

        ✅ flushAutomatically = true
			معناها: قبل تنفيذ الكويري، Spring بيعمل flush للـ persistence context.

			الهدف: يضمن إن كل التغييرات اللي حصلت في الكيانات تتحفظ في قاعدة البيانات قبل تنفيذ الكويري
			
			
  - 
  
  @Transactional(rollbackFor = Exception.class)
		public void processOrder(Order order) throws Exception {
			orderRepository.save(order);

			// Suppose this throws IOException (Checked Exception)
			invoiceService.generateInvoice(order);
		}
		
   الطبيعي بدون rollbackFor:
	لو كتبت @Transactional من غير أي حاجة، Spring بس هيرجع الترانزكشن لو حصل RuntimeException أو Error.

	لو حصل Checked Exception (زي IOException أو SQLException) مش هيعمل Rollback لوحده.
	
	
	
	@Transactional(rollbackFor = Exception.class)   /// make Rollback in all cases if exception happends
		يعني لو حصل أي Exception (سواء Runtime أو Checked Exception)، 
		هيتم إلغاء كل العمليات اللي حصلت جوه الترانزكشن (Rollback).
		⬅️ بمعنى آخر، كأن مفيش حاجة اتسجلت في قاعدة البيانات.
		



-  JPA Auditing : 
            JPA Auditing allows you to automatically populate fields like:
			  [ createdBy  ,  createdDate  , lastModifiedBy  , lastModifiedDate ]
	
  Steps : 
      1- Add Auditing Fields to Your Entity class OR Based Entity where any class can extend from it 
	           - and you annotied class with @EntityListeners({AuditingEntityListener.class})
			   
		@MappedSuperclass is a JPA annotation used to define base entity classes that other entities can inherit fields from
		      , but it's not a full entity itself.   
			   
			   
	     @MappedSuperclass
         @EntityListeners(AuditingEntityListener.class)
		public class BaseEntity {

		   @CreatedDate
			@Column(updatable = false)
			private LocalDateTime createdAt;

			@Column(updatable = false)
			@CreatedBy
			private String createdBy;

			@Column(insertable = false)
			@LastModifiedDate
			private LocalDateTime updatedAt;


			@Column(insertable = false)
			@LastModifiedBy
			private String updatedBy;
		}
			   
	  2- Create AuditorAware Bean  
	  
	      @Component("auditAwareImpl")
	     public class AuditorAwareImpl implements AuditorAware<String> {

				@Override
				public Optional<String> getCurrentAuditor() {
					
					// should get userName from spring security
					return Optional.of("test user");
				}

			}
	  
	  
	  3- Enable Auditing   on Main Class of application 
                     @EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")

 



  -  Hibernate Validators :
  
           It allows you to declaratively apply constraints on your Java beans (usually entities) 
		   to ensure data validity before persisting or processing
		  @Validated annotation is a class-level annotation that we can use to tell Spring to validate parameters 
		     that are passed into a method of the annotated class.   
			 
   - you can apply validation aslo by adding this depenecy 
            <dependency>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-starter-validation</artifactId>
		    </dependency>


			| Annotation          | Usage                                               
			| ------------------- | -------------------------------------------------------- 
			| `@NotNull`          | Field must not be `null`                                 
			| `@NotEmpty`         | Field must not be empty                                  
			| `@NotBlank`         | Field must not be blank (non-empty + no whitespace only) 
			| `@Size(min=, max=)` | Size constraints on Strings, Collections, Arrays         
			| `@Min(value)`       | Minimum value for numeric fields                         
			| `@Max(value)`       | Maximum value for numeric fields                         
			| `@Email`            | Email format validation  
              @Past(message = "The date must be in the past")			
              @PastOrPresent(message = "The date must be in the past or present")
              @Future(message = "The date must be in the future")
			 ---------------------------------------------------------------------------

			 
	Example :
			@NotNull(message = "Name must not be null")
			@Size(min = 2, max = 30, message = "Name length must be between 2 and 30")
			private String name;

			@Email(message = "Email must be valid")
			@NotBlank(message = "Email must not be blank")
			private String email;

			@Min(value = 18, message = "Age must be at least 18")
			private int age;
			
	to apply validation of your entity 
	
     	@PostMapping("/users")
		public ResponseEntity<?> createUser(@Valid @RequestBody User user) {
			// If validation fails, Spring Boot returns 400 Bad Request with validation errors automatically.
			// Otherwise, proceed to save user.
		}
		
   Result :  but we don't know what the  root casue or problem 
		{
			"type": "about:blank",
			"title": "Bad Request",
			"status": 400,
			"detail": "Invalid request content.",
			"instance": "/api/create"
		}
		
		
  so if we need to let the api return the message validation of parmater or any field insdide the requestBody class
we need to overide Exception in our GlobalException

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) 
			
			{
        Map<String, String> validationErrors = new HashMap<>();
        List<ObjectError> validationErrorList = ex.getBindingResult().getAllErrors();

        validationErrorList.forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String validationMsg = error.getDefaultMessage();
            validationErrors.put(fieldName, validationMsg);
        });
        return new ResponseEntity<>(validationErrors, HttpStatus.BAD_REQUEST);
    }
	
	   result: its run as expected
        { 
			"mobileNumber": " mobile length must be 10 digit",
			"name": " the name size must be between to 5 to 10"
        }
		
		
 1- you can aslo Create your customer Validator :
   
   
   steps : 
      1- Create Interface and name of interface will be the Validation name most of code it's same except the message
	                                   you write .
	  
				@Documented
				@Constraint(validatedBy = MyCustomValidator.class)
				@Target({ ElementType.FIELD })
				@Retention(RetentionPolicy.RUNTIME)
				public @interface MyConstraint {
					
					String message() default "Invalid value";
					Class<?>[] groups() default {};
					Class<? extends Payload>[] payload() default {};
					
				}
				
	 2-  apply the implemention logic in sperated class 
	 
	 public class MyCustomValidator implements ConstraintValidator<MyConstraint, String> {
			
			public boolean isValid(String value, ConstraintValidatorContext context) {
				return value != null && value.startsWith("ABC");
			}
		}
		
	   	
	    @MyConstraint
		private String code;