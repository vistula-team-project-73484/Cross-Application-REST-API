package vistula.edu.pl.CRUD_App;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route
public class MainView extends VerticalLayout {

    private Product current = new Product();

    public MainView(ProductRepository repo, PartnerClient partner) {
        var grid = new Grid<Product>();
        grid.setHeight("300px");
        grid.addColumn(Product::getId).setHeader("ID");
        grid.addColumn(Product::getName).setHeader("Name");
        grid.addColumn(Product::getDescription).setHeader("Description");
        grid.addColumn(Product::getPrice).setHeader("Price");
        grid.addColumn(Product::getStock).setHeader("Stock");

        var name = new TextField("Name");
        var description = new TextField("Description");
        var price = new BigDecimalField("Price");
        var stock = new IntegerField("Stock");

        var binder = new Binder<Product>();
        binder.forField(name).asRequired("Required")
                .bind(Product::getName, Product::setName);
        binder.forField(description)
                .bind(Product::getDescription, Product::setDescription);
        binder.forField(price).asRequired("Required")
                .withValidator(v -> v.signum() >= 0, "Min 0")
                .bind(Product::getPrice, Product::setPrice);
        binder.forField(stock).asRequired("Required")
                .withValidator(v -> v >= 0, "Min 0")
                .bind(Product::getStock, Product::setStock);

        Runnable reset = () -> {
            current = new Product();
            grid.asSingleSelect().clear();
            binder.readBean(null);
        };
        grid.asSingleSelect().addValueChangeListener(e -> {
            if (e.getValue() != null) {
                current = e.getValue();
                binder.readBean(current);
            }
        });

        var save = new Button("Save", e -> {
            if (binder.writeBeanIfValid(current)) {
                repo.save(current);
                grid.setItems(repo.findAll());
                reset.run();
            }
        });
        var delete = new Button("Delete", e -> {
            if (current.getId() != null) {
                repo.delete(current);
                grid.setItems(repo.findAll());
                reset.run();
            }
        });
        var clear = new Button("New", e -> reset.run());

        grid.setItems(repo.findAll());
        add(new H2("Our products"), grid,
                new HorizontalLayout(name, description, price, stock),
                new HorizontalLayout(save, delete, clear));

        var external = new Grid<PartnerClient.PartnerProduct>();
        external.setHeight("300px");
        external.addColumn(PartnerClient.PartnerProduct::id).setHeader("ID");
        external.addColumn(PartnerClient.PartnerProduct::name).setHeader("Name");
        external.addColumn(PartnerClient.PartnerProduct::description).setHeader("Description");
        external.addColumn(PartnerClient.PartnerProduct::price).setHeader("Price");
        external.addColumn(PartnerClient.PartnerProduct::stock).setHeader("Stock");

        var status = new Span();
        Runnable load = () -> {
            var result = partner.fetch();
            external.setItems(result.orElse(List.of()));
            status.setText(result.isPresent() ? "Source: partner API" : "Partner API unavailable");
        };
        add(new H2("External supplier products"), status,
                new Button("Refresh", e -> load.run()), external);
        load.run();
    }
}