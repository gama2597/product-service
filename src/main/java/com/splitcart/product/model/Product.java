
package com.splitcart.product.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


/*
 * @Document vincula esta clase con la colección "products" de MongoDB.
 * Lombok genera getters, setters y constructores para evitar código repetitivo.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class Product {

  @Id private String id;
  private String name;
  private String category;
  private Double price;
}
