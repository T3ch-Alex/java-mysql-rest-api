package com.alex.pdv.cart;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alex.pdv.cart.dto.AddItemToCart;
import com.alex.pdv.cart.dto.ResponseCart;
import com.alex.pdv.cart.dto.ResponseListCart;
import com.alex.pdv.item.Item;
import com.alex.pdv.item.ItemRepository;
import com.alex.pdv.product.Product;
import com.alex.pdv.product.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final ItemRepository itemRepository;
    private final ProductRepository productRepository;

    public CartService(
            CartRepository cartRepository,
            ItemRepository itemRepository,
            ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.itemRepository = itemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public ResponseCart create() {
        Cart cart = new Cart();
        Cart saved = cartRepository.save(cart);

        return new ResponseCart(saved, "Carrinho criado", null);
    }

    public ResponseListCart getAll() {
        List<Cart> carts = this.cartRepository.findAll();

        return new ResponseListCart(carts, "Vendas retornadas com sucesso!", null);
    }

    @Transactional
    public ResponseCart addItem(Long cartId, AddItemToCart data) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        Product product = productRepository.findById(data.productId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        Item item = new Item(
                product,
                data.quantity(),
                product.getUn());

        cart.addItem(item);

        cartRepository.save(cart);

        return new ResponseCart(cart, "Item adicionado ao carrinho", null);
    }

    @Transactional
    public ResponseCart removeItem(Long cartId, Long itemId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        cart.removeItem(item);

        cartRepository.save(cart);

        return new ResponseCart(cart, "Item removido do carrinho", null);
    }

    @Transactional
    public ResponseCart checkout(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));

        for (Item item : cart.getItems()) {
            Product product = item.getProduct();
            product.decreaseStock(item.getQuantity());
        }

        cart.checkout();

        cartRepository.save(cart);

        return new ResponseCart(cart, "Checkout realizado com sucesso", null);
    }

    public ResponseCart getById(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalStateException("Carrinho não encontrado"));

        return new ResponseCart(cart, "Carrinho encontrado", null);
    }
}
