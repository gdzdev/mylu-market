package org.galdamezlu.market.persistencia.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ComprasProductoPK implements Serializable {

    @Column(name = "id_compras")
    private Integer compraId;

    @Column(name = "id_producto")
    private Integer productoId;

    public Integer getCompraId() {
        return compraId;
    }

    public void setCompraId(Integer compraId) {
        this.compraId = compraId;
    }

    public Integer getProductoId() {
        return productoId;
    }

    public void setProductoId(Integer productoId) {
        this.productoId = productoId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ComprasProductoPK that = (ComprasProductoPK) o;
        return Objects.equals(compraId, that.compraId) && Objects.equals(productoId, that.productoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(compraId, productoId);
    }
}
