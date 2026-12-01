// 2.a the cell
class ElementListe {
    private EmpruntNB value;
    private ElementListe next;

    public ElementListe(EmpruntNB value) {
        this.value = value;
        this.next = null;
    }

    public EmpruntNB getValue()          { return value; }
    public ElementListe getNext()        { return next; }
    public void setNext(ElementListe n)  { this.next = n; }
}
