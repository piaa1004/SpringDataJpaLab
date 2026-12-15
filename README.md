# SpringDataJpaLab

[Spring Data JPA 공식 문서](https://docs.spring.io/spring-data/jpa/reference/)를 장별로 읽으면서, **장마다 Spring Boot 프로젝트를 하나씩 만들어** 직접 돌려 본 실험 모음입니다.

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3--3.5-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?logo=spring&logoColor=white)
![QueryDSL](https://img.shields.io/badge/QueryDSL-0769AD)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![H2](https://img.shields.io/badge/H2-09476B)

> 2026년 2월부터 7월까지 만들었습니다. 문서의 예제를 옮기는 데서 끝내지 않고, 실행해서 쿼리와 동작을 확인할 수 있게 컨트롤러와 서비스를 붙였습니다. 일부 모듈에는 API 호출 예시를 정리한 README가 따로 있습니다.

<br>

## 목차

- [한눈에 보기](#한눈에-보기)
- [모듈 구성](#모듈-구성)
- [실행 환경](#실행-환경)

<br>

## 한눈에 보기

<p align="center">
  <img src="docs/images/overview.png" alt="모듈 지도: 리포지터리 만들기 · Query Methods · JPA Query · 프로젝션 · 락 · 트랜잭션 · 인덱스" width="100%">
</p>

<br>

## 모듈 구성

| 폴더 | 문서 장 | 확인한 내용 |
|---|---|---|
| `GettingStart` | Getting Started | 엔티티와 리포지터리 기본 구성 |
| `CoreConcepts` | Core Concepts | `CrudRepository`, `JpaRepository` 기본 메서드 |
| `DefiningRepositoryInterfaces` | Defining Repository Interfaces | 공통 기반 리포지터리(`@NoRepositoryBean`)로 노출할 메서드 고르기 |
| `Configuration` | Configuration | H2와 MySQL 두 데이터소스를 함께 쓰기: `@EnableJpaRepositories`를 패키지별로 나누고, `EntityManagerFactory`와 `TransactionManager`를 따로 지정 |
| `PersistingEntities` | Persisting Entities | `Persistable.isNew()`로 `save()`가 persist와 merge 중 무엇을 할지 정하기, `@Version`으로 낙관적 락 실패 확인 |
| `DefiningQueryMethods/QueryLookupStrategies` | Query Lookup Strategies | `CREATE_IF_NOT_FOUND` 전략 |
| `DefiningQueryMethods/QueryCreation` | Query Creation | 메서드 이름으로 쿼리 만들기, 연관 엔티티 속성 탐색 |
| `DefiningQueryMethods/ReservedMethodNames` | Reserved Method Names | `findById`처럼 이름이 예약된 메서드의 동작 |
| `DefiningQueryMethods/PagingIteratingLargeResultsSortingLimiting` | Paging, Sorting, Limiting | `Page`, `Slice`, `Sort`, `Top`/`First`로 결과 제한 |
| `DefiningQueryMethods/KeysetPaging` | Scrolling (Keyset) | `Window`와 `KeysetScrollPosition`을 이용한 커서 기반 페이징, 커서를 문자열로 인코딩해 API로 주고받기 |
| `DefiningQueryMethods/RepositoryMethodsReturningCollectionsorIterables` | Returning Collections | `Streamable`을 감싼 사용자 정의 컬렉션 타입(`Products`) 반환 |
| `DefiningQueryMethods/StreamingQueryResults` | Streaming Query Results | `Stream<T>` 반환과 try-with-resources로 커넥션 정리 |
| `JPAQueryMethods/UsingQuery` | Using @Query | `@Query`로 JPQL 직접 쓰기, `LIKE` 표현식, 위치 기반과 이름 기반 파라미터 |
| `JPAQueryMethods/UsingJPANamedQueries` | Named Queries | `@NamedQuery`와 `@Query(name = ...)` |
| `JPAQueryMethods/UsingSort` | Using Sort | `Sort`와 `JpaSort.unsafe()` |
| `JPAQueryMethods/Scrolling` | Scrolling | Offset 방식과 Keyset 방식의 `Window` 비교 |
| `JPAQueryMethods/OtherMethodsQueryDSL` | Querydsl Extension | 사용자 정의 리포지터리(`UserRepositoryCustom` + `Impl`)에서 QueryDSL 쓰기 |
| `Projections` | Projections | 인터페이스 프로젝션(중첩 포함), DTO(record) 프로젝션, 동적 프로젝션 `<T> findBy...(Class<T>)` |
| `Locking` | Locking | `@Lock(PESSIMISTIC_WRITE)`를 건 조회를 두 스레드에서 동시에 실행해 대기하는 모습 확인 |
| `Transactionality` | Transactionality | 서비스 계층(facade)에서 트랜잭션 경계 잡기, AOP로 트랜잭션 시작과 종료 로그 남기기 |
| `Index` | 인덱스 | `@Table(indexes = ...)`로 단일·복합 인덱스 정의(주석을 풀고 다시 실행해 인덱스 유무 비교), 이메일·이름 조회 API |

<br>

## 실행 환경

- Java 17 이상, Maven Wrapper(`mvnw`) 포함
- Spring Boot 3.3 ~ 3.5 (모듈마다 다름)
- DB: 대부분 MySQL을 씁니다. `Configuration`은 H2와 MySQL을 함께 씁니다. 접속 정보는 각 모듈의 `application.yml`에 있는 로컬 개발용 값이니 자기 환경에 맞게 바꿔서 실행하세요.

```bash
cd DefiningQueryMethods/KeysetPaging
./mvnw spring-boot:run
```
