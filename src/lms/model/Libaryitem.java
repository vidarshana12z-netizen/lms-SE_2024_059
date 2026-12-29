package src.lms.model;

public abstract class Libaryitem implements Loanable{

        private String id;
        private String title;
        private boolean isBorrowed;
        private Member loanMember;

        public Libaryitem(String id, String title) {
            setTitle(title);
            setId(id);
            isBorrowed = false;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setId(String id) {
            if(id==null||id.trim().isBlank()){
               throw new IllegalArgumentException("Id cannot be blank");
            }else{
                this.id = id.trim();
            }
        }
        public void setTitle(String Title) {
            if(Title == null || Title.trim().isBlank()){
                throw new IllegalArgumentException("Title cannot be blank");
            }else{
                this.title = Title.trim();
            }
        }

        public void loan(Member m) {
            loanMember = m;
            isBorrowed = true;


        }

        public void returnItem() {
            loanMember = null;
            isBorrowed = false;
        }

        public double calculateLateFee(int daysLate) {
            return daysLate *10.0;
        }

        @Override
        public String toString() {
            // TODO: return readable text about this item, e.g.
            // Book{id='B001', title='Clean Code', borrowed=false}

            String str = "{id='%s', title='%s', borrowed='%s'}";
            String result = String.format(str,id,title,isBorrowed);

            return result;
        }
    }


