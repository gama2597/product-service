
package com.splitcart.product.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * Lombok genera getters, setters y constructores para construir las
 * respuestas del endpoint de disponibilidad.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Availability {

  private String sku;
  private int available;
}
