/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

/**
 *
 * @author pedro
 */
@Entity
@Table(name = "visitante", catalog = "banco_central", schema = "")
@NamedQueries({
    @NamedQuery(name = "Visitante.findAll", query = "SELECT v FROM Visitante v"),
    @NamedQuery(name = "Visitante.findByIdVisitante", query = "SELECT v FROM Visitante v WHERE v.idVisitante = :idVisitante"),
    @NamedQuery(name = "Visitante.findByNome", query = "SELECT v FROM Visitante v WHERE v.nome = :nome"),
    @NamedQuery(name = "Visitante.findByCpf", query = "SELECT v FROM Visitante v WHERE v.cpf = :cpf"),
    @NamedQuery(name = "Visitante.findByEmpresa", query = "SELECT v FROM Visitante v WHERE v.empresa = :empresa"),
    @NamedQuery(name = "Visitante.findByHoraEntrada", query = "SELECT v FROM Visitante v WHERE v.horaEntrada = :horaEntrada"),
    @NamedQuery(name = "Visitante.findByDataEntrada", query = "SELECT v FROM Visitante v WHERE v.dataEntrada = :dataEntrada"),
    @NamedQuery(name = "Visitante.findByCaminhoFoto", query = "SELECT v FROM Visitante v WHERE v.caminhoFoto = :caminhoFoto")})
public class Visitante implements Serializable {
    @Transient
    private PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_visitante")
    private Integer idVisitante;
    @Column(name = "nome")
    private String nome;
    @Column(name = "cpf")
    private String cpf;
    @Column(name = "empresa")
    private String empresa;
    @Column(name = "hora_entrada")
    @Temporal(TemporalType.TIME)
    private Date horaEntrada;
    @Column(name = "data_entrada")
    @Temporal(TemporalType.DATE)
    private Date dataEntrada;
    @Lob
    @Column(name = "motivo_visita")
    private String motivoVisita;
    @Column(name = "caminho_foto")
    private String caminhoFoto;

    public Visitante() {
    }

    public Visitante(Integer idVisitante) {
        this.idVisitante = idVisitante;
    }

    public Integer getIdVisitante() {
        return idVisitante;
    }

    public void setIdVisitante(Integer idVisitante) {
        Integer oldIdVisitante = this.idVisitante;
        this.idVisitante = idVisitante;
        changeSupport.firePropertyChange("idVisitante", oldIdVisitante, idVisitante);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        String oldNome = this.nome;
        this.nome = nome;
        changeSupport.firePropertyChange("nome", oldNome, nome);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        String oldCpf = this.cpf;
        this.cpf = cpf;
        changeSupport.firePropertyChange("cpf", oldCpf, cpf);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        String oldEmpresa = this.empresa;
        this.empresa = empresa;
        changeSupport.firePropertyChange("empresa", oldEmpresa, empresa);
    }

    public Date getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(Date horaEntrada) {
        Date oldHoraEntrada = this.horaEntrada;
        this.horaEntrada = horaEntrada;
        changeSupport.firePropertyChange("horaEntrada", oldHoraEntrada, horaEntrada);
    }

    public Date getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(Date dataEntrada) {
        Date oldDataEntrada = this.dataEntrada;
        this.dataEntrada = dataEntrada;
        changeSupport.firePropertyChange("dataEntrada", oldDataEntrada, dataEntrada);
    }

    public String getMotivoVisita() {
        return motivoVisita;
    }

    public void setMotivoVisita(String motivoVisita) {
        String oldMotivoVisita = this.motivoVisita;
        this.motivoVisita = motivoVisita;
        changeSupport.firePropertyChange("motivoVisita", oldMotivoVisita, motivoVisita);
    }

    public String getCaminhoFoto() {
        return caminhoFoto;
    }

    public void setCaminhoFoto(String caminhoFoto) {
        String oldCaminhoFoto = this.caminhoFoto;
        this.caminhoFoto = caminhoFoto;
        changeSupport.firePropertyChange("caminhoFoto", oldCaminhoFoto, caminhoFoto);
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idVisitante != null ? idVisitante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Visitante)) {
            return false;
        }
        Visitante other = (Visitante) object;
        if ((this.idVisitante == null && other.idVisitante != null) || (this.idVisitante != null && !this.idVisitante.equals(other.idVisitante))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "View.Visitante[ idVisitante=" + idVisitante + " ]";
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }
    
}
