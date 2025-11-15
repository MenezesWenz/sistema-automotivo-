# 🚗 Sistema Automotivo – Gerenciamento de Veículos

Projeto desenvolvido como atividade acadêmica para a disciplina de Programação Orientada a Objetos, utilizando Java, Spring Boot, MySQL e uma interface web simples feita em HTML, CSS e JavaScript. O sistema implementa um CRUD completo para gerenciamento de veículos.

---

## 📌 Objetivo do Sistema
O objetivo é permitir o controle do estoque de veículos, possibilitando:
- Cadastro de veículos  
- Visualização da lista completa  
- Edição dos dados  
- Remoção de veículos  
- Armazenamento permanente no banco MySQL

---

## 🧱 Tecnologias Utilizadas

### **Backend**
- Java 17  
- Spring Boot (Web, JPA, DevTools)  
- MySQL Connector  
- Maven  

### **Frontend**
- HTML5  
- CSS3  
- JavaScript (Fetch API para comunicação com a API)

### **Banco de Dados**
- MySQL 8 (XAMPP ou Docker)

---

## 🗂️ Estrutura do Projeto
/src
/main
/java
/controller
/model
/repository
/resources
application.properties
/static
index.html
pom.xml


---

## 🔧 Funcionalidades (CRUD)
### ✔️ Create  
Permite cadastrar novos veículos.

### ✔️ Read  
Lista todos os veículos salvos.

### ✔️ Update  
Permite editar qualquer dado de um veículo existente.

### ✔️ Delete  
Remove veículos permanentemente do banco.

---

## 🧬 Entidades do Sistema

### **Veículo**
A entidade principal representa um veículo e contém:
- id  
- marca  
- modelo  
- ano  
- cor  
- placa  

---

## 🧠 Conceitos de POO aplicados

### **Classes**
A classe `Veiculo` é o objeto principal do domínio.

### **Atributos**
Todos os dados (marca, modelo, ano etc.) são atributos privados.

### **Métodos**
A classe possui getters e setters para manipular os dados.

### **Encapsulamento**
Os atributos privados garantem segurança dos dados.

### **Herança**
O repositório herda da interface `JpaRepository`, ganhando automaticamente métodos de CRUD.

### **Abstração**
O frontend conversa com o controller sem conhecer detalhes internos do banco ou da lógica Java.

---

## 📁 Requisitos Funcionais

1. O sistema deve permitir cadastrar veículos  
2. O sistema deve listar todos os veículos  
3. O sistema deve permitir editar veículos existentes  
4. O sistema deve permitir excluir veículos  
5. Os dados devem ser armazenados em banco MySQL  
6. O frontend deve se comunicar com o backend via API REST  

---

## 📁 Requisitos Não Funcionais

1. O sistema deve ser simples e fácil de usar  
2. O código deve ser modular e organizado  
3. A API deve seguir boas práticas REST  
4. O banco deve garantir integridade e persistência dos dados  
5. A aplicação deve iniciar rapidamente e responder em tempo adequado  

---

## 🗄️ Configuração do Banco de Dados

Exemplo de `application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/veiculosdb 
spring.datasource.username=root
spring.datasource.password****
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Criação do banco:
```sql
CREATE DATABASE veiculos;
