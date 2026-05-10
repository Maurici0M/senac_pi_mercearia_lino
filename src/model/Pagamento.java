package model;

import enums.PaymentType;

public class Pagamento {

    private int id;
    private int fk_id_venda;
    private PaymentType tipo_pagamento;

    //CONSTRUTOR
    public Pagamento() {

    }

    public Pagamento(
            int id,
            int fk_id_venda,
            PaymentType tipo_pagamento
    ) {
        this.id = id;
        this.fk_id_venda = fk_id_venda;
        this.tipo_pagamento = tipo_pagamento;
    }

    //GETTER
    public int getId() {
        return id;
    }

    public int getFk_id_venda() {
        return fk_id_venda;
    }

    public PaymentType getTipo_pagamento() {
        return tipo_pagamento;
    }

    //SETTER
    public void setId(int id) {
        this.id = id;
    }

    public void setFk_id_venda(int fk_id_venda) {
        this.fk_id_venda = fk_id_venda;
    }

    public void setTipo_pagamento(PaymentType tipo_pagamento) {
        this.tipo_pagamento = tipo_pagamento;
    }

}
