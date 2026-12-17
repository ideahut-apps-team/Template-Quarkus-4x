package org.hibernate.property.access.internal;

import java.lang.invoke.MethodHandles;
import java.util.Map;

import org.hibernate.accessor.AccessorFactory;
import org.hibernate.accessor.reflection.impl.ReflectionAccessorFactory;
import org.hibernate.accessor.spi.AccessorConfiguration;
import org.hibernate.property.access.spi.PropertyAccessorService;

/*
 * Replace class yang sudah ada dengan ReflectionAccessorFactory.
 * Ini trik agar tidak menggunakan bytebuddy yang akan membuat class dinamis di runtime.
 * Untuk solve error saat membuat native image (yang tidak membolehkan pembuatan class secara dinamis),
 * sedangkan dalam prosesnya ByteBuddyPropertyAccessorService bawaan tetap dijalankan.
 */
public class ByteBuddyPropertyAccessorService implements PropertyAccessorService {
	private static final long serialVersionUID = -2071824095764064219L;
	
	private final transient ReflectionAccessorFactory factory;

	public ByteBuddyPropertyAccessorService(Map<String, Object> configurationValues) {
		final MethodHandles.Lookup lookup = MethodHandles.lookup();
		this.factory = new ReflectionAccessorFactory(new AccessorConfiguration(lookup, configurationValues));
	}

	@Override
	public AccessorFactory hibernateAccessorFactory() {
		return factory;
	}
	
}
